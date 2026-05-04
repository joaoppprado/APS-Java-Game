package unip.aps.example;

public class Aliado extends NPC {

    public Aliado(String nome) {
        super(nome, "Aliado", "Vamos melhorar a cidade!");
    }

    @Override
    public void interagir() {
        System.out.println(nome + ": " + dialogo);
    }

    public void concederRecompensa(Jogador jogador) {
        jogador.receberRecompensa(30);
        System.out.println(nome + " te deu uma recompensa!");
    }
}