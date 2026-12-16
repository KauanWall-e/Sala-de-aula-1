package atividade06;

public class Cachorro {
    String nome;
    String raca;
    int idade;

    public void latir() {
        System.out.println(nome + ": Au au!");
    }

    public void brincar() {
        System.out.println(nome + " está correndo atrás da bolinha.");
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome + " | Raça: " + raca + " | Idade: " + idade + " anos");
    }
}
