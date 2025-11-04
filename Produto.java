package model;

public class Produto {
    private String nomeProduto;
    private double preco;

    public Produto(String nomeProduto, double preco) {
        this.nomeProduto = nomeProduto;
        this.preco = preco;
    }

    public String getnomeProduto() {
        return nomeProduto;
    }

    public double getPreco() {
        return preco;
    }
}