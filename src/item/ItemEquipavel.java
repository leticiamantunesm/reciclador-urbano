package item;

/**
 * Contrato para itens que podem ser equipados (armas e EPIs).
 * (Interface)
 */
// (Interface)
public interface ItemEquipavel {

    int getBonusDano();

    int getBonusDefesa();

    String getSlot();
}
