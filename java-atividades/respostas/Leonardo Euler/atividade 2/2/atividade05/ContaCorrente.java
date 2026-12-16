package atividade05;

public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    public void setTaxaSaque(double taxaSaque) {
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: O valor de saque deve ser positivo.");
            return;
        }
        double totalDebito = valor + taxaSaque;
        if (totalDebito <= getSaldo()) {
            setSaldo(getSaldo() - totalDebito);
            System.out.printf("Saque de R$ %.2f (+ R$ %.2f de taxa) realizado na Conta Corrente de %s.%n",
                    valor, taxaSaque, getTitular());
        } else {
            System.out.println("Erro: Saldo insuficiente para cobrir o saque e a taxa.");
        }
    }
}
