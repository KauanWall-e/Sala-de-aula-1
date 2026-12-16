public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("Ian Enilson", 1000.00, 2.50);
        ContaPoupanca poupança = new ContaPoupanca("Ian Enilson", 500.00, 0.01);

        System.out.println("--- Conta corrente ---");
        corrente.exibirSaldo();
        corrente.depositar(200.00);
        corrente.sacar(100.00);
        corrente.sacar(2000.00);
        corrente.exibirSaldo();

        System.out.println();
        System.out.println("--- Conta poupança ---");
        poupança.exibirSaldo();
        poupança.depositar(100.00);
        poupança.sacar(50.00);
        poupança.aplicarRendimento();
        poupança.exibirSaldo();
    }
}
