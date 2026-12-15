public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("O Pequeno Príncipe", 1943, "Antoine de Saint-Exupery");
        Revista revista1 = new Revista("Superinteressante", 2026, 480);
        Revista revista2 = new Revista("Veja", 2026, 2950);

        livro1.exibirInformacoes();
        System.out.println();
        livro2.exibirInformacoes();
        System.out.println();
        revista1.exibirInformacoes();
        System.out.println();
        revista2.exibirInformacoes();
    }
}
