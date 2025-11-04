package view;
import model
public class Main{
    public static void main(String[] args) {
        Produto produto = new Produto("Caneta", 2.50);
        Qtde qtde = new qtde(produto, 10);
        qtde.MostrarNota();
    }
}