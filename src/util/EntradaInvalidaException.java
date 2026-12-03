package util;

/**
 * Excecao customizada para entradas invalidas do usuario no console.
 * (Tratamento de Excecoes) (Heranca - extends Exception)
 */
// (Heranca) (Tratamento de Excecoes)
public class EntradaInvalidaException extends Exception {

    // (Atributo Final)
    private static final long serialVersionUID = 1L;

    // (Metodo Construtor)
    public EntradaInvalidaException(String mensagem) {
        super(mensagem);
    }

    // (Sobrecarga) - construtor com causa
    public EntradaInvalidaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
