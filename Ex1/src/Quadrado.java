
public class Quadrado extends Forma {

    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    double calcularArea() {
        System.out.println("Área: " + Math.pow(lado, 2));
        return Math.pow(lado, 2);
    }

    @Override
    void desenhar() {
        System.out.println("O quadrado esta sendo desenhado...");
    }
}
