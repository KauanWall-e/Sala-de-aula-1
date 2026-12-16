package atividade09;

public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    boolean aberto = false;

    public void abrirLivro() {
        aberto = true;
        System.out.println("O livro \"" + titulo + "\" foi aberto.");
    }

    public void fecharLivro() {
        aberto = false;
        System.out.println("O livro \"" + titulo + "\" foi fechado.");
    }

    public void mostrarDetalhes() {
        String status = aberto ? "Aberto" : "Fechado";
        System.out.println("Título: " + titulo + " | Autor: " + autor +
                " | Páginas: " + numeroPaginas + " | Status: " + status);
    }
}
