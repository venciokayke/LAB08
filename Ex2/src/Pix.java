
public class Pix implements MetodoPagamento {

    private String chavePix;

    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public boolean processarPagamento(double valor) {
        if (valor > 0) {
            System.out.println("Pagamento com Pix realizado para a chave " + chavePix);
        } else {
            System.out.println("O pagamento deve ser maior que R$0.00");
        }

        return valor > 0;
    }

}
