package unip.aps.example;

public class MissaoPlantio extends Missao {
    private int qtdArvores;

    public MissaoPlantio(int qtdArvores) {
        super("Plantio de Árvores", 50);
        this.qtdArvores = qtdArvores;
    }

    @Override
    public int executar() {
        System.out.println("Você plantou " + qtdArvores + " árvores 🌱");
        return pontos;
    }
}