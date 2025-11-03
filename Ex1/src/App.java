
import java.util.ArrayList;

public class App {

    public static void main(String[] args) {
        ArrayList<Forma> array = new ArrayList<>();

        Quadrado quadrado = new Quadrado(5.0);
        Triangulo triangulo = new Triangulo(8.5, 5.7);
        Circulo circulo = new Circulo(7.3);

        array.add(quadrado);
        array.add(triangulo);
        array.add(circulo);

        for (int i = 0; i < array.size(); i++) {
            array.get(i).desenhar();
            array.get(i).calcularArea();
        }
    }
}
