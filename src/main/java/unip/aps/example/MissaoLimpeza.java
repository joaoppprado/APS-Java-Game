package unip.aps.example;

public class MissaoLimpeza extends Missao {
    private int kgLixo;

    public MissaoLimpeza(int kgLixo) {
        super("Limpeza Urbana", 40);
        this.kgLixo = kgLixo;
    }

    @Override
    public int executar() {
        System.out.println("Você removeu " + kgLixo + "kg de lixo 🧹");
        return pontos;
    }
}