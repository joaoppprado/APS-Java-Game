package unip.aps.example;

import java.util.Random;

public class MissaoDenuncia extends Missao {
    private static final Random random = new Random();

    public MissaoDenuncia() {
        super("Denúncia de Poluição");
    }

    @Override
    public ResultadoMissao executar(Jogador jogador) {
        int pontosGanhos = random.nextInt(26) + 25;
        int tempoGasto = random.nextInt(3) + 1;

        jogador.adicionarDenunciaFeita();

        System.out.println("Você registrou uma denúncia ambiental.");
        System.out.println("As autoridades foram notificadas.");

        return new ResultadoMissao(pontosGanhos, tempoGasto, true);
    }
}