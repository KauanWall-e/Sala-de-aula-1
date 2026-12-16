package atividade05;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = Math.max(0.0, saldo);
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Depósito de R$ %.2f realizado na conta de %s.%n", valor, titular);
        } else {
            System.out.println("Erro: O valor de depósito deve ser positivo.");
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: O valor de saque deve ser positivo.");
        } else if (valor <= saldo) {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado na conta de %s.%n", valor, titular);
        } else {
            System.out.println("Erro: Saldo insuficiente.");
        }
    }

    public void exibirSaldo() {
        System.out.printf("Titular: %s | Saldo Atual: R$ %.2f%n", titular, saldo);
    }
}
