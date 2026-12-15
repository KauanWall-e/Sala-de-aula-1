public class Retangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        super();
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public void exibirResultado() {
        System.out.println("--- Retângulo ---");
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        super.exibirResultado();
    }
}
