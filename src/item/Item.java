package item;

/**
 * Representa um item generico do jogo.
 * (Classe Abstrata)
 */
// (Classe Abstrata)
public abstract class Item {

    // (Encapsulamento) (Atributo Final)
    private final String nome;
    private final String descricao;
    private final int preco;

    // (Metodo Construtor)
    public Item(String nome, String descricao, int preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getPreco() {
        return preco;
    }

    // (Metodo Abstrato) - cada subclasse descreve seu uso
    public abstract String descreverUso();

    @Override
    public String toString() {
        return nome + " (" + preco + " creditos) - " + descricao;
    }
}
