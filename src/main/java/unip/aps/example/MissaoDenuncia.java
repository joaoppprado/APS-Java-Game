package unip.aps.example;

public class MissaoDenuncia extends Missao {

    public MissaoDenuncia() {
        super("Denunciar Poluição", 60);
    }

    @Override
    public int executar() {
        System.out.println("Você denunciou um caso de poluição 🚨");
        return pontos;
    }
}