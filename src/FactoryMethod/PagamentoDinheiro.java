package FactoryMethod;

public class PagamentoDinheiro implements IPagamento {

    public String processar() {
        return "Pagamento em dinheiro recebido";
    }

    public String cancelar() {
        return "Pagamento em dinheiro devolvido";
    }
}