package tests.FactoryMethod;

import FactoryMethod.IPagamento;
import FactoryMethod.PagamentoFactory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PagamentoDinheiroTest {

    @Test
    void deveProcessarDinheiro() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Dinheiro");
        assertEquals("Pagamento em dinheiro recebido", pagamento.processar());
    }

    @Test
    void deveCancelarDinheiro() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Dinheiro");
        assertEquals("Pagamento em dinheiro devolvido", pagamento.cancelar());
    }
}