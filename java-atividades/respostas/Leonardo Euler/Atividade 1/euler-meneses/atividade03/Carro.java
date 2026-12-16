package atividade03;

public class Carro {
    String modelo;
    String marca;
    int ano;
    boolean ligado;

    public void ligar() {
        if (ligado) {
            System.out.println("Aviso: O " + modelo + " já está ligado!");
        } else {
            ligado = true;
            System.out.println("O " + modelo + " foi ligado.");
        }
    }

    public void desligar() {
        if (!ligado) {
            System.out.println("Aviso: O " + modelo + " já está desligado.");
        } else {
            ligado = false;
            System.out.println("O " + modelo + " foi desligado.");
        }
    }

    public void exibirInformacoes() {
        String status = ligado ? "Ligado" : "Desligado";
        System.out.println(marca + " " + modelo + " (" + ano + ") - Status: " + status);
    }
}
