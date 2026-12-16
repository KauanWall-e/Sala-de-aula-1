package atividade07;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Código Limpo", 2009, "Robert C. Martin");
        Livro livro2 = new Livro("Arquitetura Limpa", 2019, "Robert C. Martin");

        Revista revista1 = new Revista("Revista Ciência Hoje", 2026, 412);
        Revista revista2 = new Revista("National Geographic Brasil", 2026, 310);

        livro1.exibirInformacoes();
        System.out.println();
        livro2.exibirInformacoes();
        System.out.println();
        revista1.exibirInformacoes();
        System.out.println();
        revista2.exibirInformacoes();
    }
}
