package atividade02;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.matricula = "2026001";
        aluno1.nome = "Ana Silva";
        aluno1.idade = 20;
        aluno1.curso = "Ciência da Computação";

        Aluno aluno2 = new Aluno();
        aluno2.matricula = "2026002";
        aluno2.nome = "Bruno Costa";
        aluno2.idade = 22;
        aluno2.curso = "Engenharia de Software";

        Aluno aluno3 = new Aluno();
        aluno3.matricula = "2026003";
        aluno3.nome = "Carla Dias";
        aluno3.idade = 19;
        aluno3.curso = "Sistemas de Informação";

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }
}
