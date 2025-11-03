public class Estagiario extends Funcionario{

    private double bolsaAuxilio;

    public Estagiario(String nome, String matricula, double salarioBase, double bolsaAuxilio) {
        super(nome, matricula, salarioBase);
        this.bolsaAuxilio = bolsaAuxilio;
    }

    public double getBolsaAuxilio() {
        return bolsaAuxilio;
    }

    public void setBolsaAuxilio(double bolsaAuxilio) {
        this.bolsaAuxilio = bolsaAuxilio;
    }

    @Override
    double calcularSalario() {

        System.out.println("Salário: " + bolsaAuxilio);

        return bolsaAuxilio;
    }

    @Override
    void realizarTarefa() {
        System.out.println("Estagiário " + getNome() + " está aprendendo e auxiliando.");
    }

}
