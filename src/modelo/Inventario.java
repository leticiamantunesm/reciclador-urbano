package modelo;

import java.util.ArrayList;
import java.util.List;

import item.Arma;
import item.Armadura;
import item.Consumivel;
import item.Item;
import item.ItemEquipavel;
import util.EntradaInvalidaException;

/**
 * Inventario do jogador com itens e equipamentos.
 * (Encapsulamento) (Polimorfismo de Classe - lista de Item)
 */
public class Inventario {

    // (Encapsulamento)
    private final List<Item> itens;
    private Arma armaEquipada;
    private Armadura armaduraEquipada;

    // (Metodo Construtor)
    public Inventario() {
        this.itens = new ArrayList<>();
        this.armaEquipada = null;
        this.armaduraEquipada = null;
    }

    public void adicionar(Item item) {
        itens.add(item);
    }

    public List<Item> getItens() {
        return itens;
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    public Armadura getArmaduraEquipada() {
        return armaduraEquipada;
    }

    public int getBonusDano() {
        return armaEquipada == null ? 0 : armaEquipada.getBonusDano();
    }

    public int getBonusDefesa() {
        return armaduraEquipada == null ? 0 : armaduraEquipada.getBonusDefesa();
    }

    /**
     * Equipa item pelo indice (1-based na UI).
     * (Tratamento de Excecoes) (Polimorfismo / Interface)
     */
    public void equipar(int indice) throws EntradaInvalidaException {
        if (indice < 0 || indice >= itens.size()) {
            throw new EntradaInvalidaException("Indice de item invalido.");
        }
        Item item = itens.get(indice);
        // (Polimorfismo) + (Interface)
        if (!(item instanceof ItemEquipavel)) {
            throw new EntradaInvalidaException("Este item nao e equipavel.");
        }
        ItemEquipavel equipavel = (ItemEquipavel) item;
        if ("ARMA".equals(equipavel.getSlot())) {
            armaEquipada = (Arma) item;
        } else if ("ARMADURA".equals(equipavel.getSlot())) {
            armaduraEquipada = (Armadura) item;
        } else {
            throw new EntradaInvalidaException("Slot de equipamento desconhecido.");
        }
    }

    /**
     * Usa consumivel pelo indice e remove do inventario.
     */
    public int usarConsumivel(int indice) throws EntradaInvalidaException {
        if (indice < 0 || indice >= itens.size()) {
            throw new EntradaInvalidaException("Indice de item invalido.");
        }
        Item item = itens.get(indice);
        if (!(item instanceof Consumivel)) {
            throw new EntradaInvalidaException("Este item nao e consumivel.");
        }
        Consumivel consumivel = (Consumivel) item;
        itens.remove(indice);
        return consumivel.getCura();
    }

    public void listar() {
        if (itens.isEmpty()) {
            System.out.println("Inventario vazio.");
            return;
        }
        for (int i = 0; i < itens.size(); i++) {
            Item item = itens.get(i);
            String marca = "";
            if (item == armaEquipada || item == armaduraEquipada) {
                marca = " [EQUIPADO]";
            }
            // (Polimorfismo de Classe) - descreverUso() da subclasse
            System.out.println((i + 1) + ") " + item.getNome() + marca + " - " + item.descreverUso());
        }
    }
}
