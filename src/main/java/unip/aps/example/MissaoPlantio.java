package unip.aps.example;

import java.util.Random;

public class MissaoPlantio extends Missao {
    private static final Random random = new Random();

    public MissaoPlantio() {
        super("Plantio de Árvores");
    }

    @Override
    public ResultadoMissao executar(Jogador jogador) {
        boolean temSemente = jogador.temItem("SEMENTE");

        int pontosGanhos;
        int tempoGasto;
        int arvoresPlantadas;

        if (temSemente) {
            jogador.removerItem("SEMENTE");

            pontosGanhos = random.nextInt(31) + 40;
            tempoGasto = random.nextInt(3) + 2;
            arvoresPlantadas = random.nextInt(4) + 4;

            System.out.println("Você usou sementes para plantar melhor!");
        } else {
            pontosGanhos = random.nextInt(21) + 20;
            tempoGasto = random.nextInt(4) + 4;
            arvoresPlantadas = random.nextInt(3) + 1;

            System.out.println("Você plantou sem sementes especiais. Foi mais demorado.");
        }

        jogador.adicionarArvoresPlantadas(arvoresPlantadas);

        System.out.println("Árvores plantadas: " + arvoresPlantadas);

        return new ResultadoMissao(pontosGanhos, tempoGasto, true);
    }
}