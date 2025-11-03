public class App {
    public static void main(String[] args){
        
        CartaoCredito cartao = new CartaoCredito("12541590489", "Kayke", "05/27");
        Boleto boleto = new Boleto("56129840894", "01/12/2025");
        Pix pix = new Pix("48948904894");
        
        realizarPagamento(cartao, 2.0);
        realizarPagamento(boleto, 15.0);
        realizarPagamento(pix, 12200);
    }

    public static void realizarPagamento(MetodoPagamento metodo, double valor){
        metodo.processarPagamento(valor);
    }
}
