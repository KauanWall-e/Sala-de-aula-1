package atividade11;

public class Televisao {
    String marca;
    int volume;
    int canal;

    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
        } else {
            System.out.println("Volume já está no máximo (100).");
        }
    }

    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
        } else {
            System.out.println("Volume já está no mínimo (0).");
        }
    }

    public void mudarCanal(int novoCanal) {
        if (novoCanal > 0) {
            canal = novoCanal;
        } else {
            System.out.println("Canal inválido.");
        }
    }

    public void exibirStatus() {
        System.out.println("TV " + marca + " | Canal: " + canal + " | Volume: " + volume);
    }
}
