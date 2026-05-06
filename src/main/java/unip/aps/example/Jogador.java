package unip.aps.example;

import java.util.ArrayList;
import java.util.List;

public class Jogador extends Personagem {
    private List<Missao> historico = new ArrayList<>();
    private List<String> recompensas = new ArrayList<>();
    private List<Item> inventario = new ArrayList<>();

    private int arvoresPlantadas;
    private int lixoLimpo;
    private int denunciasFeitas;

    public Jogador(String nome) {
        super(nome);
    }

    public ResultadoMissao realizarMissao(Missao missao) {
        System.out.println("\nExecutando tarefa: " + missao.getTitulo());

        ResultadoMissao resultado = missao.executar(this);

        if (resultado.isConcluida()) {
            receberRecompensa(resultado.getPontosGanhos());
            historico.add(missao);
            recompensas.add("+" + resultado.getPontosGanhos() + " pontos");

            System.out.println("Tarefa concluída!");
            System.out.println("Pontos ganhos: " + resultado.getPontosGanhos());
            System.out.println("Tempo gasto: " + resultado.getTempoGasto());
        }

        return resultado;
    }

    public void exibirStatus() {
        System.out.println("╔════════════════════════════════╗");
        System.out.printf("║ Jogador: %-21s║%n", getNome());
        System.out.printf("║ Nível:   %-21d║%n", getNivel());
        System.out.printf("║ Pontos:  %-21d║%n", getPontos());
        System.out.println("╚════════════════════════════════╝");
    }

    public void exibirInventario() {
        System.out.println("\n--- INVENTÁRIO ---");

        if (inventario.isEmpty()) {
            System.out.println("Seu inventário está vazio.");
            return;
        }

        for (int i = 0; i < inventario.size(); i++) {
            System.out.println((i + 1) + " - " + inventario.get(i));
        }
    }

    public boolean temItem(String tipo) {
        for (Item item : inventario) {
            if (item.getTipo().equalsIgnoreCase(tipo)) {
                return true;
            }
        }

        return false;
    }

    public void removerItem(String tipo) {
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).getTipo().equalsIgnoreCase(tipo)) {
                Item removido = inventario.remove(i);
                System.out.println("Item usado: " + removido.getNome());
                return;
            }
        }
    }

    public void adicionarItem(Item item) {
        inventario.add(item);
        System.out.println("Item adicionado ao inventário: " + item.getNome());
    }

    public void adicionarArvoresPlantadas(int quantidade) {
        arvoresPlantadas += quantidade;
    }

    public void adicionarLixoLimpo(int quantidade) {
        lixoLimpo += quantidade;
    }

    public void adicionarDenunciaFeita() {
        denunciasFeitas++;
    }

    public int getArvoresPlantadas() {
        return arvoresPlantadas;
    }

    public int getLixoLimpo() {
        return lixoLimpo;
    }

    public int getDenunciasFeitas() {
        return denunciasFeitas;
    }
}