package unip.aps.example;

import java.util.ArrayList;
import java.util.List;

public class Loja {
    private List<Item> catalogo = new ArrayList<>();

    public Loja() {
        catalogo.add(new Item("Pacote de Sementes", "SEMENTE", "Melhora uma tarefa de plantio. Item consumível.", 25));
        catalogo.add(new Item("Ferramenta de Limpeza", "FERRAMENTA", "Melhora tarefas de limpeza. Item permanente.", 80));
    }

    public void exibirCatalogo() {
        System.out.println("\n--- LOJA ECOLÓGICA ---");

        for (int i = 0; i < catalogo.size(); i++) {
            System.out.println((i + 1) + " - " + catalogo.get(i));
        }

        System.out.println("0 - Voltar");
    }

    public void comprar(Jogador jogador, int indiceItem) {
        if (indiceItem < 1 || indiceItem > catalogo.size()) {
            System.out.println("Item inválido.");
            return;
        }

        Item item = catalogo.get(indiceItem - 1);

        if (jogador.getPontos() < item.getPreco()) {
            System.out.println("Você não tem pontos suficientes para comprar este item.");
            return;
        }

        jogador.removerPontos(item.getPreco());
        jogador.adicionarItem(item);

        System.out.println("Compra realizada com sucesso!");
    }
}