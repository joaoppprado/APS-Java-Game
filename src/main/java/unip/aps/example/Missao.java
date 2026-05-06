package unip.aps.example;

public abstract class Missao {
    protected String titulo;

    public Missao(String titulo) {
        this.titulo = titulo;
    }

    public abstract ResultadoMissao executar(Jogador jogador);

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return titulo;
    }
}