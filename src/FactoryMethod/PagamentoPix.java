package FactoryMethod;

public class PagamentoPix implements IPagamento {

    public String processar() {
        return "Pagamento via Pix processado";
    }

    public String cancelar() {
        return "Pagamento via Pix estornado";
    }
}
