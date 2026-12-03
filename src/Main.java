import mundo.MotorJogo;
import util.ConsoleIO;

/**
 * Ponto de entrada do RPG textual Reciclador Urbano.
 * APS LPOO - JavaQuest de educacao ambiental na metropole.
 */
public class Main {

    public static void main(String[] args) {
        ConsoleIO.titulo("APS LPOO - Reciclador Urbano");
        MotorJogo motor = new MotorJogo();
        motor.iniciar();
        ConsoleIO.println("Obrigado por jogar!");
    }
}
