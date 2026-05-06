package unip.aps.example;

public class Dias {
    private int diaAtual;
    private int limiteDias;
    private int tempoRestante;
    private int tempoMaximoPorDia;

    public Dias(int limiteDias, int tempoMaximoPorDia) {
        this.diaAtual = 1;
        this.limiteDias = limiteDias;
        this.tempoMaximoPorDia = tempoMaximoPorDia;
        this.tempoRestante = tempoMaximoPorDia;
    }

    public void consumirTempo(int tempo) {
        tempoRestante -= tempo;

        while (tempoRestante <= 0 && !jogoAcabou()) {
            diaAtual++;
            tempoRestante += tempoMaximoPorDia;

            if (!jogoAcabou()) {
                System.out.println("\nO dia terminou. Indo para o dia " + diaAtual + "...");
            }
        }

        if (tempoRestante < 0) {
            tempoRestante = 0;
        }
    }

    public boolean jogoAcabou() {
        return diaAtual > limiteDias;
    }

    public int getDiaAtual() {
        return diaAtual;
    }

    public int getLimiteDias() {
        return limiteDias;
    }

    public int getTempoRestante() {
        return tempoRestante;
    }

    public int getTempoMaximoPorDia() {
        return tempoMaximoPorDia;
    }
}