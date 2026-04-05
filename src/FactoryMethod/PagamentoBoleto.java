package FactoryMethod;

public class PagamentoBoleto implements IPagamento {

    public String processar() {
        return "Boleto gerado e registrado";
    }

    public String cancelar() {
        return "Boleto baixado/cancelado";
    }
}
