package unip.aps.example;

public abstract class NPC extends Personagem {
    protected String tipo;
    protected String dialogo;

    public NPC(String nome, String tipo, String dialogo) {
        super(nome);
        this.tipo = tipo;
        this.dialogo = dialogo;
    }

    public abstract void interagir();
}