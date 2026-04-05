package tests.FactoryMethod;

import FactoryMethod.IPagamento;
import FactoryMethod.PagamentoFactory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PagamentoCreditoTest {

    @Test
    void deveProcessarCredito() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Credito");
        assertEquals("Pagamento via Cartão de Crédito aprovado", pagamento.processar());
    }

    @Test
    void deveCancelarCredito() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Credito");
        assertEquals("Pagamento via Cartão de Crédito cancelado", pagamento.cancelar());
    }
}
