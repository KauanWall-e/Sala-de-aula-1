package atividade12;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto();
        p1.nome = "Monitor 24\"";
        p1.preco = 890.00;
        p1.quantidade = 8;

        Produto p2 = new Produto();
        p2.nome = "Headset USB";
        p2.preco = 199.90;
        p2.quantidade = 3;

        p1.mostrarEstoque();
        p1.adicionarEstoque(5);
        p1.retirarEstoque(4);
        p1.mostrarEstoque();

        System.out.println();

        p2.mostrarEstoque();
        p2.retirarEstoque(5); // Impede estoque negativo
        p2.retirarEstoque(2);
        p2.mostrarEstoque();
    }
}
