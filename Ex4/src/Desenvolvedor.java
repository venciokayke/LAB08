
public class Desenvolvedor extends Funcionario {

    private String linguagemPreferida;
    private int anosExperiencia;

    public Desenvolvedor(String nome, String matricula, double salarioBase, String linguagemPreferida,
            int anosExperiencia) {
        super(nome, matricula, salarioBase);
        this.linguagemPreferida = linguagemPreferida;
        this.anosExperiencia = anosExperiencia;
    }

    public String getLinguagemPreferida() {
        return linguagemPreferida;
    }

    public void setLinguagemPreferida(String linguagemPreferida) {
        this.linguagemPreferida = linguagemPreferida;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }

    @Override
    double calcularSalario() {

        double total = getSalarioBase() * ((0.1 * anosExperiencia) + 1);
        System.out.println("Salário " + total);
        return total;
    }


    @Override
    void realizarTarefa() {
        System.out.println("Desenvolvedor " + getNome() + " está codificando em " + linguagemPreferida);
    }
}
