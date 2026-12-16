package atividade02;

public class Aluno {
    String nome;
    int idade;
    String curso;
    String matricula; // Desafio

    public void exibirDados() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Curso: " + curso);
        System.out.println("-----------------------------");
    }
}
