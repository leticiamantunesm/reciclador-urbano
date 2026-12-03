package util;

import java.util.Scanner;

/**
 * Classe utilitaria para leitura e escrita no console.
 * (Classe Final) - nao deve ser herdada
 */
// (Classe Final)
public final class ConsoleIO {

    // (Atributo Estatico) (Atributo Final) (Encapsulamento)
    private static final Scanner SCANNER = new Scanner(System.in);

    // (Metodo Construtor) privado - impede instancia (utilitario)
    private ConsoleIO() {
    }

    public static void println(String texto) {
        System.out.println(texto);
    }

    public static void print(String texto) {
        System.out.print(texto);
    }

    public static void linha() {
        System.out.println("----------------------------------------");
    }

    public static void titulo(String texto) {
        linha();
        System.out.println("  " + texto);
        linha();
    }

    /**
     * Le uma linha de texto do usuario.
     */
    public static String lerLinha(String prompt) {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) {
            return "";
        }
        return SCANNER.nextLine().trim();
    }

    /**
     * Le um inteiro; lanca EntradaInvalidaException se nao for numero.
     * (Tratamento de Excecoes)
     */
    public static int lerInteiro(String prompt) throws EntradaInvalidaException {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) {
            throw new EntradaInvalidaException("Nenhuma entrada disponivel.");
        }
        String bruto = SCANNER.nextLine().trim();
        try {
            return Integer.parseInt(bruto);
        } catch (NumberFormatException e) {
            throw new EntradaInvalidaException("Valor numerico invalido: \"" + bruto + "\"", e);
        }
    }

    /**
     * Le inteiro dentro de um intervalo [min, max], repetindo ate acertar.
     */
    public static int lerOpcao(String prompt, int min, int max) {
        int tentativas = 0;
        while (true) {
            try {
                int valor = lerInteiro(prompt);
                if (valor < min || valor > max) {
                    throw new EntradaInvalidaException(
                            "Opcao fora do intervalo (" + min + " a " + max + ").");
                }
                return valor;
            } catch (EntradaInvalidaException e) {
                // (Tratamento de Excecoes)
                tentativas++;
                println("Erro: " + e.getMessage() + " Tente novamente.");
                if (!SCANNER.hasNextLine() || tentativas >= 20) {
                    println("Encerrando leitura de opcao (entrada esgotada). Usando valor minimo.");
                    return min;
                }
            }
        }
    }
}
