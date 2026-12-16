package atividade13;

public class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    public void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado " + marca + " ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado " + marca + " desligado.");
    }

    public void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho antes de ajustar a temperatura.");
            return;
        }
        if (temperatura < 30) {
            temperatura++;
            System.out.println("Temperatura aumentada para " + temperatura + " °C.");
        } else {
            System.out.println("Temperatura máxima atingida (30 °C).");
        }
    }

    public void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho antes de ajustar a temperatura.");
            return;
        }
        if (temperatura > 16) {
            temperatura--;
            System.out.println("Temperatura diminuída para " + temperatura + " °C.");
        } else {
            System.out.println("Temperatura mínima atingida (16 °C).");
        }
    }
}
