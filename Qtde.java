package  model ;

public class Qtde {
    private Produto produto;
    private int quantidade;   

    public Qtde(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double calcularTotal() {
        return produto.getPreco() * quantidade;
    }

    public void MostrarNota() {
        System.out.println("Nota de Venda");
        System.out.println("Produto: " + produto.getnomeProduto());
        System.out.println("Quantidade: " + getQuantidade());
        System.out.printf("Preço Unitário: R$ %.2f\n", produto.getPreco());
        System.out.printf("Preço Total: R$ %.2f\n", calcularTotal());
    }

}