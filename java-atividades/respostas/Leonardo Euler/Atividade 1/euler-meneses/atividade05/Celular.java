package atividade05;

public class Celular {
    String marca;
    String modelo;
    int bateria;

    public void ligar() {
        if (bateria > 0) {
            System.out.println(marca + " " + modelo + " está ligando...");
        } else {
            System.out.println(marca + " " + modelo + " está sem bateria.");
        }
    }

    public void carregarBateria(int carga) {
        if (carga > 0) {
            bateria = Math.min(100, bateria + carga);
            System.out.println(modelo + " carregado. Nível atual: " + bateria + "%");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Bateria: " + bateria + "%");
    }
}
