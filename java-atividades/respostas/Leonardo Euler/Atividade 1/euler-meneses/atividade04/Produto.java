package atividade04;

public class Produto {
    String nome;
    double preco;
    int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    // Desafio
    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco -= preco * (percentual / 100.0);
            System.out.printf("Desconto de %.1f%% aplicado em %s.%n", percentual, nome);
        } else {
            System.out.println("Percentual de desconto inválido.");
        }
    }

    public void exibirProduto() {
        System.out.printf("Produto: %s | Preço Unitário: R$ %.2f | Qtd: %d | Total em Estoque: R$ %.2f%n",
                nome, preco, quantidade, calcularValorEstoque());
    }
}
