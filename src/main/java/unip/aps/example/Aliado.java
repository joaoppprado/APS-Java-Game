package unip.aps.example;

import java.util.Random;

public class Aliado extends NPC {

    public Aliado(String nome) {
        super(nome, "Aliado", "Vamos melhorar a cidade!");
    }

    @Override
    public void interagir() {
        System.out.println(nome + ": " + dialogo);
    }

    public void concederRecompensa(Jogador jogador) {
        Random random = new Random();
        int sorteio = random.nextInt(4);

        switch (sorteio) {
            case 0:
                jogador.receberRecompensa(30);
                System.out.println(nome + " te deu 30 pontos!");
                break;

            case 1:
                jogador.adicionarItem(new Item("Semente recebida", "SEMENTE", "Uma semente dada por um aliado.", 0));
                break;

            case 2:
                jogador.adicionarItem(new Item("Ferramenta simples", "FERRAMENTA", "Ferramenta doada por um aliado.", 0));
                break;

            default:
                System.out.println(nome + " tentou ajudar, mas nada aconteceu.");
                break;
        }
    }
}