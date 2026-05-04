package unip.aps.example;

public class Instituicao {
    private String nome;
    private int limitePI;

    public Instituicao(String nome, int limitePI) {
        this.nome = nome;
        this.limitePI = limitePI;
    }

    public void avaliarJogador(Jogador jogador) {
        System.out.println("Instituição " + nome + " avaliando jogador...");
        if (jogador.getPontos() > limitePI) {
            System.out.println("Parabéns! Cidade mais sustentável!");
        } else {
            System.out.println("Ainda precisa melhorar...");
        }
    }
}