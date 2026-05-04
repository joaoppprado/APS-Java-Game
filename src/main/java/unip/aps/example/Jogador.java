package unip.aps.example;

import java.util.*;

public class Jogador extends Personagem {
    private List<Missao> historico = new ArrayList<>();
    private List<String> recompensas = new ArrayList<>();

    public Jogador(String nome) {
        super(nome);
    }

    public void realizarMissao(Missao missao) {
        System.out.println("\nExecutando missão: " + missao.getTitulo());
        int pontosGanhos = missao.executar();
        receberRecompensa(pontosGanhos);
        historico.add(missao);
        recompensas.add("+" + pontosGanhos + " pontos");
    }
}