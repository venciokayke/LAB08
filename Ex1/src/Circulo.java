
public class Circulo extends Forma {

    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    @Override
    double calcularArea() {
        double area = Math.PI * Math.pow(raio, 2);
        System.out.println("Área do círculo: " + area);
        return area;
    }

    @Override
    void desenhar() {
        System.out.println("O círculo esta sendo desenhado...");
    }
}
