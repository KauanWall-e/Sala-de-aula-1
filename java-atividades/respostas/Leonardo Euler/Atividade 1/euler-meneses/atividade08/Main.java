package atividade08;

public class Main {
    public static void main(String[] args) {
        Lampada lamp1 = new Lampada();
        lamp1.cor = "Branca Fria";
        lamp1.potencia = 12;
        lamp1.ligar();

        Lampada lamp2 = new Lampada();
        lamp2.cor = "Amarela Quente";
        lamp2.potencia = 9;
        lamp2.desligar();

        lamp1.mostrarEstado();
        lamp2.mostrarEstado();
    }
}
