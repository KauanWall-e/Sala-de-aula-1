package atividade05;

public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Euler Meneses", 1000.00, 5.00);
        ContaPoupanca cp = new ContaPoupanca("Mariana Lima", 800.00, 0.005);

        cc.depositar(200.00);
        cc.sacar(150.00);
        cc.exibirSaldo();

        System.out.println();

        cp.depositar(300.00);
        cp.sacar(150.00);
        cp.exibirSaldo();
    }
}
