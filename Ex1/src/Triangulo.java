
public class Triangulo extends Forma {

    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    double calcularArea() {
        System.out.println("Área: " + (base * altura) / 2);
        return (base * altura) / 2;
    }

    @Override
    void desenhar() {
        System.out.println("O Triângulo esta sendo desenhado...");
    }

}
