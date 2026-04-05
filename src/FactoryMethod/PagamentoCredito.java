package FactoryMethod;

public class PagamentoCredito implements IPagamento {

    public String processar() {
        return "Pagamento via Cartão de Crédito aprovado";
    }

    public String cancelar() {
        return "Pagamento via Cartão de Crédito cancelado";
    }
}
