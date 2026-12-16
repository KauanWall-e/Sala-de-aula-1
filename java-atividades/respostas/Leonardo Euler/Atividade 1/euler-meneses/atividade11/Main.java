package atividade11;

public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao();
        tv.marca = "LG";
        tv.volume = 99;
        tv.canal = 5;

        tv.exibirStatus();
        tv.aumentarVolume();
        tv.aumentarVolume(); // Testa limite máximo 100
        tv.mudarCanal(12);
        tv.diminuirVolume();
        tv.exibirStatus();
    }
}
