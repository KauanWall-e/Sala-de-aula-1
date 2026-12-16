package atividade01;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Euler Meneses";
        conta1.numeroConta = "12345-6";
        conta1.saldo = 500.00;

        conta1.exibirSaldo();
        conta1.depositar(250.50);
        conta1.exibirSaldo();
        conta1.sacar(100.00);
        conta1.exibirSaldo();
    }
}
