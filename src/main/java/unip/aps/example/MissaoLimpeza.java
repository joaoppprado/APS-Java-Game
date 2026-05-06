package unip.aps.example;

import java.util.Random;

public class MissaoLimpeza extends Missao {
    private static final Random random = new Random();

    public MissaoLimpeza() {
        super("Limpeza de Lixo");
    }

    @Override
    public ResultadoMissao executar(Jogador jogador) {
        boolean temFerramenta = jogador.temItem("FERRAMENTA");

        int pontosGanhos;
        int tempoGasto;
        int kgLixo;

        if (temFerramenta) {
            pontosGanhos = random.nextInt(31) + 45;
            tempoGasto = random.nextInt(3) + 2;
            kgLixo = random.nextInt(11) + 15;

            System.out.println("Você usou uma ferramenta de limpeza!");
        } else {
            pontosGanhos = random.nextInt(21) + 20;
            tempoGasto = random.nextInt(4) + 4;
            kgLixo = random.nextInt(11) + 5;

            System.out.println("Você limpou o lixo manualmente. Foi mais difícil.");
        }

        jogador.adicionarLixoLimpo(kgLixo);

        System.out.println("Lixo limpo: " + kgLixo + " kg");

        return new ResultadoMissao(pontosGanhos, tempoGasto, true);
    }
}