
import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        ArrayList<Funcionario> array = new ArrayList<>();

        Gerente gerente = new Gerente("Ana", "001", 5000.0, 1500);
        Desenvolvedor dev = new Desenvolvedor("Carlos", "002", 4000.0, "Java", 3);
        Estagiario estagiario = new Estagiario("Maria", "003", 0, 1200);

        array.add(gerente);
        array.add(dev);
        array.add(estagiario);

        for(int i = 0; i < array.size(); i++){
            array.get(i).realizarTarefa();
            array.get(i).calcularSalario();
            System.out.println("========================");
        }
    }
}
