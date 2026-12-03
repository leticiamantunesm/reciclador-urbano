package item;

/**
 * Ferramenta/arma equipavel que aumenta o dano.
 * (Heranca) (Interface - ItemEquipavel)
 */
// (Heranca)
public class Arma extends Item implements ItemEquipavel {

    // (Encapsulamento)
    private final int bonusDano;

    // (Metodo Construtor)
    public Arma(String nome, String descricao, int preco, int bonusDano) {
        super(nome, descricao, preco);
        this.bonusDano = bonusDano;
    }

    // (Sobrecarga) - arma basica sem preco de loja
    public Arma(String nome, int bonusDano) {
        this(nome, "Ferramenta de reciclagem", 0, bonusDano);
    }

    @Override
    // (Sobrescrita) (Polimorfismo de Classe)
    public String descreverUso() {
        return "Equipe para +"+ bonusDano + " de dano.";
    }

    @Override
    // (Interface)
    public int getBonusDano() {
        return bonusDano;
    }

    @Override
    public int getBonusDefesa() {
        return 0;
    }

    @Override
    public String getSlot() {
        return "ARMA";
    }
}
