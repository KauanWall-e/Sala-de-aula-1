package atividade09;

public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", false, 12);
        Computador pc = new Computador("Dell", false, "Linux Ubuntu");

        tv.exibirEstado();
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();

        System.out.println();

        pc.exibirEstado();
        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
    }
}
