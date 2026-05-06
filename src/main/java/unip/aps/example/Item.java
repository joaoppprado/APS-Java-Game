package unip.aps.example;

public class Item {
    private String nome;
    private String tipo;
    private String descricao;
    private int preco;

    public Item(String nome, String tipo, String descricao, int preco) {
        this.nome = nome;
        this.tipo = tipo;
        this.descricao = descricao;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return nome + " [" + tipo + "] - " + descricao + " | Preço: " + preco + " pontos";
    }
}