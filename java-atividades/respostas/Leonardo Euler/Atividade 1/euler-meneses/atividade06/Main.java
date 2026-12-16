package atividade06;

public class Main {
    public static void main(String[] args) {
        Cachorro dog1 = new Cachorro();
        dog1.nome = "Rex";
        dog1.raca = "Pastor Alemão";
        dog1.idade = 4;

        Cachorro dog2 = new Cachorro();
        dog2.nome = "Luna";
        dog2.raca = "Golden Retriever";
        dog2.idade = 2;

        Cachorro dog3 = new Cachorro();
        dog3.nome = "Thor";
        dog3.raca = "Bulldog";
        dog3.idade = 5;

        Cachorro[] cachorros = {dog1, dog2, dog3};
        for (Cachorro c : cachorros) {
            c.exibirDados();
            c.latir();
            c.brincar();
            System.out.println("-----------------------------");
        }
    }
}
