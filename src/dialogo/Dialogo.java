package dialogo;

import modelo.Jogador;
import modelo.Npc;
import util.ConsoleIO;

/**
 * Dialogo textual entre jogador e NPC.
 * (Encapsulamento)
 */
public class Dialogo {

    // (Encapsulamento)
    private final Npc npc;
    private final String contexto;

    // (Metodo Construtor)
    public Dialogo(Npc npc, String contexto) {
        this.npc = npc;
        this.contexto = contexto;
    }

    /**
     * Executa o dialogo com escolhas de tom de fala.
     * Algumas escolhas alteram vida/creditos.
     */
    public void executar(Jogador jogador) {
        ConsoleIO.titulo("Dialogo com " + npc.getNome());
        ConsoleIO.println(contexto);
        ConsoleIO.println(npc.getNome() + " (" + npc.getFuncao() + "): Ola, reciclador! A cidade precisa de voce.");
        ConsoleIO.println("");
        ConsoleIO.println("Como deseja falar?");
        ConsoleIO.println("1) " + TipoFala.SERENO.getRotulo());
        ConsoleIO.println("2) " + TipoFala.BRAVO.getRotulo());
        ConsoleIO.println("3) " + TipoFala.PERGUNTAR.getRotulo());
        ConsoleIO.println("4) " + TipoFala.RESPONDER.getRotulo());

        int opcao = ConsoleIO.lerOpcao("Escolha: ", 1, 4);
        TipoFala tipo = mapear(opcao);
        aplicarEfeito(jogador, tipo);
    }

    private TipoFala mapear(int opcao) {
        switch (opcao) {
            case 1:
                return TipoFala.SERENO;
            case 2:
                return TipoFala.BRAVO;
            case 3:
                return TipoFala.PERGUNTAR;
            default:
                return TipoFala.RESPONDER;
        }
    }

    private void aplicarEfeito(Jogador jogador, TipoFala tipo) {
        ConsoleIO.println("");
        switch (tipo) {
            case SERENO:
                ConsoleIO.println("Voce: Estou pronto para ajudar com calma e metodo.");
                ConsoleIO.println(npc.getNome() + ": Otimo. Cooperacao e o caminho. (+5 creditos)");
                jogador.adicionarCreditos(5);
                break;
            case BRAVO:
                ConsoleIO.println("Voce: Chega de poluicao! Vamos limpar isso agora!");
                ConsoleIO.println(npc.getNome() + ": Entusiasmo e bom, mas cuidado com o estresse. (-3 vida)");
                jogador.receberDano(3);
                break;
            case PERGUNTAR:
                ConsoleIO.println("Voce: Onde comeca a triagem e o que priorizar?");
                ConsoleIO.println(npc.getNome() + ": Plastico, metal e papel separados. Leve este kit. (+cura 8)");
                jogador.curar(8);
                break;
            case RESPONDER:
                ConsoleIO.println("Voce: Ja separei material em casa e vim reforcar a cooperativa.");
                ConsoleIO.println(npc.getNome() + ": Excelente exemplo! (+8 creditos, +5 XP)");
                jogador.adicionarCreditos(8);
                jogador.adicionarXp(5);
                break;
            default:
                break;
        }
        ConsoleIO.println("");
        ConsoleIO.println("Status: " + jogador.statusResumo());
        ConsoleIO.linha();
    }
}
