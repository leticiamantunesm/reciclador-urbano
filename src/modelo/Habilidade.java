package modelo;

/**
 * Habilidade usavel em combate.
 * (Classe) (Encapsulamento)
 */
public class Habilidade {

    // (Atributo Final)
    private final String nome;
    private final String descricao;
    private final String atributoBase; // FORCA, DESTREZA, INTELIGENCIA, CURA
    private final int multiplicador;

    // (Metodo Construtor)
    public Habilidade(String nome, String descricao, String atributoBase, int multiplicador) {
        this.nome = nome;
        this.descricao = descricao;
        this.atributoBase = atributoBase;
        this.multiplicador = multiplicador;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getAtributoBase() {
        return atributoBase;
    }

    public int getMultiplicador() {
        return multiplicador;
    }

    @Override
    public String toString() {
        return nome + " - " + descricao;
    }
}
