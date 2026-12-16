public class Revista extends MaterialBiblioteca {
    private int edicao;

    public Revista(String titulo, int anoPublicacao, int edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("--- Revista ---");
        super.exibirInformacoes();
        System.out.println("Edição: " + edicao);
        System.out.println("Prazo de empréstimo: " + calcularPrazoEmprestimo() + " dias");
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 7;
    }
}
