public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        // Na poupança o saque nao tem cobranca de taxa.
        super.sacar(valor);
    }

    public void aplicarRendimento() {
        double rendimento = getSaldo() * taxaRendimento;
        creditar(rendimento);
        System.out.printf("Rendimento de R$ %.2f aplicado.%n", rendimento);
    }
}
