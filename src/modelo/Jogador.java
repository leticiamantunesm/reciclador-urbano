package modelo;

import item.Item;

/**
 * Personagem controlado pelo usuario.
 * (Heranca) (Sobrescrita) (Encapsulamento)
 */
// (Heranca)
public class Jogador extends Personagem {

    // (Encapsulamento)
    private int creditos;
    private int xp;
    private String arquetipo;
    private final Inventario inventario;

    // (Atributo Estatico) - quantos recicladores foram criados nesta sessao
    private static int totalJogadoresCriados = 0;

    // (Metodo Construtor)
    public Jogador(String nome, String arquetipo, int vida, int forca, int inteligencia, int destreza) {
        super(nome, vida, forca, inteligencia, destreza, 2);
        this.arquetipo = arquetipo;
        this.creditos = 30;
        this.xp = 0;
        this.inventario = new Inventario();
        totalJogadoresCriados++;
        carregarHabilidadesPadrao();
    }

    // (Sobrecarga) - cria jogador com creditos iniciais customizados
    public Jogador(String nome, String arquetipo, int vida, int forca, int inteligencia, int destreza, int creditos) {
        this(nome, arquetipo, vida, forca, inteligencia, destreza);
        this.creditos = creditos;
    }

    private void carregarHabilidadesPadrao() {
        adicionarHabilidade(new Habilidade(
                "Golpe de Vassoura", "Ataque baseado em forca.", "FORCA", 4));
        adicionarHabilidade(new Habilidade(
                "Separacao Rapida", "Ataque baseado em destreza.", "DESTREZA", 4));
        adicionarHabilidade(new Habilidade(
                "Conscientizar", "Ataque leve de inteligencia; enfraquece a defesa.", "INTELIGENCIA", 2));
        adicionarHabilidade(new Habilidade(
                "Reciclar Energia", "Recupera um pouco de vida (1x por combate).", "CURA", 12));
    }

    public int getCreditos() {
        return creditos;
    }

    public void adicionarCreditos(int valor) {
        creditos += valor;
    }

    public boolean gastarCreditos(int valor) {
        if (valor > creditos) {
            return false;
        }
        creditos -= valor;
        return true;
    }

    public int getXp() {
        return xp;
    }

    public void adicionarXp(int valor) {
        xp += valor;
    }

    public String getArquetipo() {
        return arquetipo;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public static int getTotalJogadoresCriados() {
        // (Atributo Estatico)
        return totalJogadoresCriados;
    }

    public void pegarItem(Item item) {
        inventario.adicionar(item);
    }

    @Override
    // (Sobrescrita)
    public int getDefesaEfetiva() {
        return getDefesaBase() + inventario.getBonusDefesa();
    }

    @Override
    // (Sobrescrita) (Polimorfismo de Classe)
    public int atacar(Personagem alvo, Habilidade habilidade) {
        if ("CURA".equals(habilidade.getAtributoBase())) {
            int cura = calcularPoder(habilidade);
            curar(cura);
            return -cura; // valor negativo sinaliza cura
        }

        int poder = calcularPoder(habilidade) + inventario.getBonusDano();
        int dano = Math.max(1, poder - alvo.getDefesaEfetiva());

        if ("INTELIGENCIA".equals(habilidade.getAtributoBase())) {
            // Conscientizar: dano menor, mas reduz defesa base do alvo
            dano = Math.max(1, dano - 2);
            alvo.setDefesaBase(Math.max(0, alvo.getDefesaBase() - 1));
        }

        alvo.receberDano(dano);
        return dano;
    }

    @Override
    // (Sobrescrita)
    public String statusResumo() {
        return super.statusResumo()
                + " | Creditos: " + creditos
                + " | XP: " + xp
                + " | Classe: " + arquetipo;
    }
}
