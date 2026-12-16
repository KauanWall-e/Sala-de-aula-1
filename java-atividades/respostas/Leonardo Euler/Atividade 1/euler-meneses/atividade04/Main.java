package atividade04;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", 3500.00, 5);
        Produto p2 = new Produto("Mouse Sem Fio", 120.00, 20);
        Produto p3 = new Produto("Teclado Mecânico", 280.00, 10);

        p1.exibirProduto();
        p2.exibirProduto();
        p3.exibirProduto();

        System.out.println();
        p1.aplicarDesconto(10);
        p1.exibirProduto();
    }
}
