package unip.aps.example;

public class Vilao extends NPC {

    public Vilao(String nome) {
        super(nome, "Vilão", "A poluição não importa!");
    }

    @Override
    public void interagir() {
        System.out.println(nome + ": " + dialogo);
    }

    public void sabotar() {
        System.out.println(nome + " sabotou o meio ambiente 😡");
    }
}