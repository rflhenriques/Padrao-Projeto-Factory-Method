import FactoryMethod.IPagamento;
import FactoryMethod.PagamentoFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Processamento de Pagamentos ===");

        try {
            IPagamento pagPix = PagamentoFactory.obterPagamento("Pix");
            System.out.println(pagPix.processar());

            IPagamento pagBoleto = PagamentoFactory.obterPagamento("Boleto");
            System.out.println(pagBoleto.processar());

            IPagamento pagDinheiro = PagamentoFactory.obterPagamento("Dinheiro");
            System.out.println(pagDinheiro.processar());

            System.out.println("\nA tentar processar um pagamento inválido...");
            IPagamento pagInvalido = PagamentoFactory.obterPagamento("Invalido");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }
    }
}