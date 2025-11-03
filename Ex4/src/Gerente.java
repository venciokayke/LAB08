
public class Gerente extends Funcionario {

    private double bonus;

    public Gerente(String nome, String matricula, double salarioBase, double bonus) {
        super(nome, matricula, salarioBase);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    double calcularSalario() {

        System.out.println("Salário: " + (getSalarioBase() + bonus));

        return getSalarioBase() + bonus;
    }

    @Override
    void realizarTarefa() {
        System.out.println("Gerente " + getNome() + " está gerenciando a equipe.");
    }
}
