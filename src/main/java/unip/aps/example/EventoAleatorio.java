package unip.aps.example;

import java.util.Random;

public class EventoAleatorio {
    private static final Random random = new Random();

    public static String sortearEvento() {
        int sorteio = random.nextInt(100);

        if (sorteio < 25) {
            return "INIMIGO";
        } else if (sorteio < 45) {
            return "ALIADO";
        } else if (sorteio < 60) {
            return "DENUNCIA";
        } else if (sorteio < 80) {
            return "ITEM";
        } else {
            return "NADA";
        }
    }
}