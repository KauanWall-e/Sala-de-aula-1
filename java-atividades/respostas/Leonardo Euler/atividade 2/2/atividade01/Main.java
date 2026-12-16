package atividade01;

public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Silva", 6500.00, 1500.00);
        Vendedor vendedor = new Vendedor("Ana Souza", 2800.00, 950.00);

        gerente.exibirDados();
        vendedor.exibirDados();
    }
}
