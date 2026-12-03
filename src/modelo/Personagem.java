package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Personagem generico do RPG.
 * (Classe Abstrata) (Encapsulamento)
 */
// (Classe Abstrata)
public abstract class Personagem {

    // (Encapsulamento) (Modificadores de Acesso) - atributos privados
    private String nome;
    private int vida;
    private int vidaMaxima;
    private int forca;
    private int inteligencia;
    private int destreza;
    private int defesaBase;

    // (Atributo Final) - lista de habilidades do personagem
    private final List<Habilidade> habilidades;

    // (Metodo Construtor)
    public Personagem(String nome, int vida, int forca, int inteligencia, int destreza, int defesaBase) {
        this.nome = nome;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.destreza = destreza;
        this.defesaBase = defesaBase;
        this.habilidades = new ArrayList<>();
    }

    // (Sobrecarga) - construtor simplificado
    public Personagem(String nome, int vida, int forca, int inteligencia, int destreza) {
        this(nome, vida, forca, inteligencia, destreza, 0);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getForca() {
        return forca;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public int getDestreza() {
        return destreza;
    }

    public int getDefesaBase() {
        return defesaBase;
    }

    public void setDefesaBase(int defesaBase) {
        this.defesaBase = defesaBase;
    }

    public List<Habilidade> getHabilidades() {
        return habilidades;
    }

    public void adicionarHabilidade(Habilidade habilidade) {
        habilidades.add(habilidade);
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void receberDano(int dano) {
        int real = Math.max(0, dano);
        vida = Math.max(0, vida - real);
    }

    public void curar(int quantidade) {
        vida = Math.min(vidaMaxima, vida + Math.max(0, quantidade));
    }

    /**
     * Defesa efetiva usada no calculo de dano.
     * Pode ser sobrescrita por subclasses (ex.: jogador com EPI).
     */
    public int getDefesaEfetiva() {
        return defesaBase;
    }

    /**
     * Calcula o poder de ataque a partir da habilidade.
     */
    public int calcularPoder(Habilidade habilidade) {
        String base = habilidade.getAtributoBase();
        int atributo;
        if ("FORCA".equals(base)) {
            atributo = forca;
        } else if ("DESTREZA".equals(base)) {
            atributo = destreza;
        } else if ("INTELIGENCIA".equals(base)) {
            atributo = inteligencia;
        } else if ("CURA".equals(base)) {
            atributo = inteligencia;
        } else {
            atributo = forca;
        }
        return atributo + habilidade.getMultiplicador();
    }

    /**
     * Aplica ataque em outro personagem.
     * (Polimorfismo de Classe)
     */
    // (Metodo Abstrato)
    public abstract int atacar(Personagem alvo, Habilidade habilidade);

    public String statusResumo() {
        return nome + " | Vida: " + vida + "/" + vidaMaxima
                + " | F:" + forca + " I:" + inteligencia + " D:" + destreza
                + " | Def: " + getDefesaEfetiva();
    }
}
