package modelo;

import java.util.Random;

/**
 * Antagonista controlado pelo computador.
 * (Heranca) (Sobrescrita)
 */
// (Heranca)
public class Inimigo extends Personagem {

    // (Atributo Final)
    private final boolean chefe;
    private final int recompensaCreditos;
    private final int recompensaXp;
    private final Random random;

    // (Metodo Construtor)
    public Inimigo(String nome, int vida, int forca, int inteligencia, int destreza,
                   int defesaBase, boolean chefe, int recompensaCreditos, int recompensaXp) {
        super(nome, vida, forca, inteligencia, destreza, defesaBase);
        this.chefe = chefe;
        this.recompensaCreditos = recompensaCreditos;
        this.recompensaXp = recompensaXp;
        this.random = new Random();
        carregarHabilidades();
    }

    // (Sobrecarga) - inimigo comum padrao
    public Inimigo(String nome, int vida, int forca, int destreza) {
        this(nome, vida, forca, 3, destreza, 1, false, 10, 15);
    }

    private void carregarHabilidades() {
        adicionarHabilidade(new Habilidade(
                "Poluir", "Ataque sujo baseado em forca.", "FORCA", chefe ? 6 : 3));
        adicionarHabilidade(new Habilidade(
                "Entulho Voador", "Ataque baseado em destreza.", "DESTREZA", chefe ? 5 : 2));
        if (chefe) {
            adicionarHabilidade(new Habilidade(
                    "Nuvem Toxica", "Ataque baseado em inteligencia.", "INTELIGENCIA", 4));
        }
    }

    public boolean isChefe() {
        return chefe;
    }

    public int getRecompensaCreditos() {
        return recompensaCreditos;
    }

    public int getRecompensaXp() {
        return recompensaXp;
    }

    /**
     * Escolhe habilidade aleatoria para o turno do computador.
     */
    public Habilidade escolherHabilidadeAutomatica() {
        int indice = random.nextInt(getHabilidades().size());
        return getHabilidades().get(indice);
    }

    @Override
    // (Sobrescrita) (Polimorfismo de Classe)
    public int atacar(Personagem alvo, Habilidade habilidade) {
        int poder = calcularPoder(habilidade);
        int dano = Math.max(1, poder - alvo.getDefesaEfetiva());
        alvo.receberDano(dano);
        return dano;
    }
}
