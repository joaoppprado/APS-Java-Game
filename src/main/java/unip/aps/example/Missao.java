package unip.aps.example;

public abstract class Missao {
    protected String titulo;
    protected int pontos;

    public Missao(String titulo, int pontos) {
        this.titulo = titulo;
        this.pontos = pontos;
    }

    public abstract int executar();

    public String getTitulo() {
        return titulo;
    }
}
