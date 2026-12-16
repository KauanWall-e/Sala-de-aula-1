package atividade09;

public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro();
        l1.titulo = "Clean Code";
        l1.autor = "Robert C. Martin";
        l1.numeroPaginas = 464;

        Livro l2 = new Livro();
        l2.titulo = "Entendendo Algoritmos";
        l2.autor = "Aditya Bhargava";
        l2.numeroPaginas = 264;

        Livro l3 = new Livro();
        l3.titulo = "O Programador Pragmático";
        l3.autor = "Andrew Hunt e David Thomas";
        l3.numeroPaginas = 352;

        l1.mostrarDetalhes();
        l1.abrirLivro();
        l1.mostrarDetalhes();
        l1.fecharLivro();

        System.out.println();
        l2.mostrarDetalhes();
        l3.mostrarDetalhes();
    }
}
