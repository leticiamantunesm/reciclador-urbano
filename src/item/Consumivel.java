package item;

/**
 * Item consumivel que restaura vida.
 * (Heranca)
 */
// (Heranca)
public class Consumivel extends Item {

    // (Encapsulamento)
    private final int cura;

    // (Metodo Construtor)
    public Consumivel(String nome, String descricao, int preco, int cura) {
        super(nome, descricao, preco);
        this.cura = cura;
    }

    // (Sobrecarga)
    public Consumivel(String nome, int cura) {
        this(nome, "Item de recuperacao", 0, cura);
    }

    public int getCura() {
        return cura;
    }

    @Override
    // (Sobrescrita) (Polimorfismo de Classe)
    public String descreverUso() {
        return "Consome para recuperar " + cura + " de vida.";
    }
}
