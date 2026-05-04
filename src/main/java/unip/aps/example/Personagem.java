package unip.aps.example;

public abstract class Personagem implements Recompensavel {
    protected String nome;
    protected int pontos;
    protected int nivel;

    public  Personagem(String nome) {
        this.nome = nome;
        this.pontos = 0;
        this.nivel = 1;
    }

    @Override
    public void receberRecompensa(int pontos){
        this.pontos += pontos;
        if(this.pontos >= this.nivel * 100){
            nivel++;
            System.out.println(this.nome + " Subiu para o nível " + nivel + "!");
        }
    }

    @Override
    public int getPontos() {
        return pontos;
    }

    public String getNome() {
        return nome;
    }
}
