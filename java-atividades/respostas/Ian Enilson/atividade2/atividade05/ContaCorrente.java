public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
        } else if (!debitar(valor + taxaSaque)) {
            System.out.println("Saldo insuficiente para saque com a taxa.");
        } else {
            System.out.printf("Saque de R$ %.2f realizado (taxa de R$ %.2f).%n", valor, taxaSaque);
        }
    }
}
