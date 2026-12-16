package atividade12;

public class Produto {
    String nome;
    double preco;
    int quantidade;

    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
            System.out.println(quantidade + " unidade(s) adicionada(s) ao estoque de " + nome + ".");
        }
    }

    public void retirarEstoque(int quantidade) {
        if (quantidade > 0 && this.quantidade - quantidade >= 0) {
            this.quantidade -= quantidade;
            System.out.println(quantidade + " unidade(s) retirada(s) do estoque de " + nome + ".");
        } else {
            System.out.println("Operação negada: estoque insuficiente de " + nome + ".");
        }
    }

    public void mostrarEstoque() {
        System.out.printf("Produto: %s | Preço: R$ %.2f | Quantidade em estoque: %d%n",
                nome, preco, quantidade);
    }
}
