public class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    public int getNumeroParcelas() {
        return numeroParcelas;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    @Override
    public void exibirComprovante() {
        System.out.println("--- Comprovante cartão ---");
        super.exibirComprovante();
        System.out.println("Parcelas: " + numeroParcelas);
        System.out.printf("Valor de cada parcela: R$ %.2f%n", getValor() / numeroParcelas);
    }
}
