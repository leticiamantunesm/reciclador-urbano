package combate;

import item.Consumivel;
import modelo.Habilidade;
import modelo.Inimigo;
import modelo.Jogador;
import modelo.Personagem;
import util.ConsoleIO;
import util.EntradaInvalidaException;

/**
 * Combate textual por turnos.
 * (Polimorfismo de Classe) - usa Personagem/atacar sem acoplar a subclasse
 */
public class Combate {

    // (Atributo Estatico) - contador global de combates
    private static int totalCombates = 0;

    // (Encapsulamento)
    private final Jogador jogador;
    private final Inimigo inimigo;
    private boolean curaUsadaNesteCombate;

    // (Metodo Construtor)
    public Combate(Jogador jogador, Inimigo inimigo) {
        this.jogador = jogador;
        this.inimigo = inimigo;
        this.curaUsadaNesteCombate = false;
        totalCombates++;
    }

    public static int getTotalCombates() {
        return totalCombates;
    }

    /**
     * Executa o combate ate um dos lados cair.
     * @return true se o jogador venceu
     */
    public boolean executar() {
        ConsoleIO.titulo(inimigo.isChefe() ? "CHEFE: " + inimigo.getNome() : "Combate: " + inimigo.getNome());
        ConsoleIO.println("Um desafio ambiental aparece!");
        ConsoleIO.println(inimigo.statusResumo());
        ConsoleIO.linha();

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            turnoJogador();
            if (!inimigo.estaVivo()) {
                break;
            }
            turnoInimigo();
        }

        if (jogador.estaVivo()) {
            ConsoleIO.println("Vitoria! " + inimigo.getNome() + " foi contido.");
            jogador.adicionarCreditos(inimigo.getRecompensaCreditos());
            jogador.adicionarXp(inimigo.getRecompensaXp());
            ConsoleIO.println("Recompensa: +" + inimigo.getRecompensaCreditos()
                    + " creditos, +" + inimigo.getRecompensaXp() + " XP.");
            return true;
        }

        ConsoleIO.println("Voce caiu... A metropole continua poluida. Game Over.");
        return false;
    }

    private void turnoJogador() {
        ConsoleIO.println("");
        ConsoleIO.println("=== Seu turno ===");
        ConsoleIO.println(jogador.statusResumo());
        ConsoleIO.println(inimigo.getNome() + " vida: " + inimigo.getVida() + "/" + inimigo.getVidaMaxima());
        ConsoleIO.println("1) Usar habilidade");
        ConsoleIO.println("2) Usar consumivel");
        ConsoleIO.println("3) Ver inventario");

        int escolha = ConsoleIO.lerOpcao("Acao: ", 1, 3);
        if (escolha == 2) {
            usarConsumivel();
            return;
        }
        if (escolha == 3) {
            jogador.getInventario().listar();
            turnoJogador();
            return;
        }

        listarHabilidades();
        int idx = ConsoleIO.lerOpcao("Habilidade: ", 1, jogador.getHabilidades().size()) - 1;
        Habilidade h = jogador.getHabilidades().get(idx);

        if ("CURA".equals(h.getAtributoBase())) {
            if (curaUsadaNesteCombate) {
                ConsoleIO.println("Reciclar Energia ja foi usada neste combate!");
                turnoJogador();
                return;
            }
            curaUsadaNesteCombate = true;
        }

        // (Polimorfismo de Classe) - atacar() resolvido em tempo de execucao
        Personagem atacante = jogador;
        int resultado = atacante.atacar(inimigo, h);
        if (resultado < 0) {
            ConsoleIO.println("Voce usa " + h.getNome() + " e recupera " + (-resultado) + " de vida.");
        } else {
            ConsoleIO.println("Voce usa " + h.getNome() + " e causa " + resultado + " de dano!");
            if ("INTELIGENCIA".equals(h.getAtributoBase())) {
                ConsoleIO.println("A defesa de " + inimigo.getNome() + " foi reduzida pela conscientizacao.");
            }
        }
    }

    private void listarHabilidades() {
        for (int i = 0; i < jogador.getHabilidades().size(); i++) {
            Habilidade h = jogador.getHabilidades().get(i);
            ConsoleIO.println((i + 1) + ") " + h);
        }
    }

    private void usarConsumivel() {
        jogador.getInventario().listar();
        try {
            int idx = ConsoleIO.lerOpcao("Numero do consumivel (0 cancela): ", 0,
                    jogador.getInventario().getItens().size());
            if (idx == 0) {
                turnoJogador();
                return;
            }
            int cura = jogador.getInventario().usarConsumivel(idx - 1);
            jogador.curar(cura);
            ConsoleIO.println("Voce consumiu o item e recuperou " + cura + " de vida.");
        } catch (EntradaInvalidaException e) {
            // (Tratamento de Excecoes)
            ConsoleIO.println("Nao foi possivel usar: " + e.getMessage());
            turnoJogador();
        }
    }

    private void turnoInimigo() {
        ConsoleIO.println("");
        ConsoleIO.println("=== Turno de " + inimigo.getNome() + " ===");
        Habilidade h = inimigo.escolherHabilidadeAutomatica();
        // (Polimorfismo de Classe)
        Personagem atacante = inimigo;
        int dano = atacante.atacar(jogador, h);
        ConsoleIO.println(inimigo.getNome() + " usa " + h.getNome() + " e causa " + dano + " de dano!");
        ConsoleIO.println("Sua vida: " + jogador.getVida() + "/" + jogador.getVidaMaxima());
    }

    /**
     * Drop padrao apos combate vitorioso (pode ser chamado pelo MotorJogo).
     */
    public static Consumivel criarDropPadrao() {
        return new Consumivel("Garrafa de Agua", "Hidratacao pos-coleta", 0, 20);
    }
}
