package unip.aps.example;

public class Instituicao {
    private String nome;
    private int metaPontos;

    public Instituicao(String nome, int metaPontos) {
        this.nome = nome;
        this.metaPontos = metaPontos;
    }

    public void avaliarJogador(Jogador jogador) {
        System.out.println("\n--- RELATÓRIO FINAL ---");
        System.out.println("Instituição: " + nome);
        System.out.println("Jogador: " + jogador.getNome());
        System.out.println("Pontos finais: " + jogador.getPontos());
        System.out.println("Meta necessária: " + metaPontos);
        System.out.println("Árvores plantadas: " + jogador.getArvoresPlantadas());
        System.out.println("Kg de lixo limpos: " + jogador.getLixoLimpo());
        System.out.println("Denúncias feitas: " + jogador.getDenunciasFeitas());

        if (jogador.getPontos() >= metaPontos) {
            System.out.println("\nParabéns! Você conseguiu tornar a cidade mais sustentável!");
            System.out.println("Resultado: VITÓRIA");
        } else {
            System.out.println("\nVocê ajudou a cidade, mas não atingiu a meta necessária.");
            System.out.println("Resultado: DERROTA");
        }
    }

    public int getMetaPontos() {
        return metaPontos;
    }
}