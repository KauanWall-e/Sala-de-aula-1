package atividade13;

public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado();
        ar.marca = "Midea";
        ar.temperatura = 17;
        ar.ligado = false;

        ar.ligar();
        ar.diminuirTemperatura(); // Vai para 16 °C
        ar.diminuirTemperatura(); // Bloqueia abaixo de 16 °C
        ar.aumentarTemperatura(); // Vai para 17 °C
        ar.desligar();
    }
}
