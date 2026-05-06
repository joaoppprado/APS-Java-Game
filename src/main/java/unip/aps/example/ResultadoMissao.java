package unip.aps.example;

public class ResultadoMissao {
    private int pontosGanhos;
    private int tempoGasto;
    private boolean concluida;

    public ResultadoMissao(int pontosGanhos, int tempoGasto, boolean concluida) {
        this.pontosGanhos = pontosGanhos;
        this.tempoGasto = tempoGasto;
        this.concluida = concluida;
    }

    public int getPontosGanhos() {
        return pontosGanhos;
    }

    public int getTempoGasto() {
        return tempoGasto;
    }

    public boolean isConcluida() {
        return concluida;
    }
}