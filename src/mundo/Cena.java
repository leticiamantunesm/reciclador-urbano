package mundo;

/**
 * Representa uma cena/local do jogo linear.
 * (Encapsulamento) (Atributo Final)
 */
public class Cena {

    private final String nome;
    private final String descricao;

    // (Metodo Construtor)
    public Cena(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }
}
