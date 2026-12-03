package modelo;

/**
 * Personagem nao jogavel para dialogos.
 * (Heranca) (Sobrescrita)
 */
// (Heranca)
public class Npc extends Personagem {

    // (Encapsulamento)
    private final String funcao;

    // (Metodo Construtor)
    public Npc(String nome, String funcao) {
        super(nome, 50, 5, 8, 5, 0);
        this.funcao = funcao;
    }

    // (Sobrecarga)
    public Npc(String nome, String funcao, int inteligencia) {
        super(nome, 50, 5, inteligencia, 5, 0);
        this.funcao = funcao;
    }

    public String getFuncao() {
        return funcao;
    }

    @Override
    // (Sobrescrita) - NPCs nao combatem de verdade
    public int atacar(Personagem alvo, Habilidade habilidade) {
        return 0;
    }

    @Override
    public String statusResumo() {
        return getNome() + " (" + funcao + ")";
    }
}
