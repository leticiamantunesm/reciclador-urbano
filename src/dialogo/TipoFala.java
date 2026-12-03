package dialogo;

/**
 * Padroes de fala predefinidos para dialogos.
 * (Enum - tipo especial de classe)
 */
public enum TipoFala {
    SERENO("Sereno"),
    BRAVO("Bravo"),
    PERGUNTAR("Perguntar"),
    RESPONDER("Responder");

    // (Atributo Final) (Encapsulamento)
    private final String rotulo;

    // (Metodo Construtor)
    TipoFala(String rotulo) {
        this.rotulo = rotulo;
    }

    public String getRotulo() {
        return rotulo;
    }
}
