package atividade04;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Smartphone", 2500.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone Bluetooth", 300.00, 6);

        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Café Especial 500g", 32.00, "15/08/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Azeite Extra Virgem", 48.00, "20/11/2027");

        eletronico1.exibirProduto();
        System.out.println();
        eletronico2.exibirProduto();
        System.out.println();
        alimento1.exibirProduto();
        System.out.println();
        alimento2.exibirProduto();
    }
}
