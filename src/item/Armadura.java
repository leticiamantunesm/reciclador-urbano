package item;

/**
 * EPI / uniforme que aumenta a defesa.
 * (Heranca) (Interface - ItemEquipavel)
 */
// (Heranca)
public class Armadura extends Item implements ItemEquipavel {

    // (Encapsulamento)
    private final int bonusDefesa;

    // (Metodo Construtor)
    public Armadura(String nome, String descricao, int preco, int bonusDefesa) {
        super(nome, descricao, preco);
        this.bonusDefesa = bonusDefesa;
    }

    // (Sobrecarga)
    public Armadura(String nome, int bonusDefesa) {
        this(nome, "Equipamento de protecao individual", 0, bonusDefesa);
    }

    @Override
    // (Sobrescrita) (Polimorfismo de Classe)
    public String descreverUso() {
        return "Equipe para +" + bonusDefesa + " de defesa.";
    }

    @Override
    public int getBonusDano() {
        return 0;
    }

    @Override
    // (Interface)
    public int getBonusDefesa() {
        return bonusDefesa;
    }

    @Override
    public String getSlot() {
        return "ARMADURA";
    }
}
