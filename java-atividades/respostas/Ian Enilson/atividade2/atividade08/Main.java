public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150.00, "ian@email.com");
        PagamentoCartao cartão = new PagamentoCartao(600.00, 3);

        pix.processarPagamento();
        pix.exibirComprovante();
        System.out.println();
        cartão.processarPagamento();
        cartão.exibirComprovante();
    }
}
