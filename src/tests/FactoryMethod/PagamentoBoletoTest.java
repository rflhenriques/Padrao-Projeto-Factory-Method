package tests.FactoryMethod;

import FactoryMethod.IPagamento;
import FactoryMethod.PagamentoFactory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PagamentoBoletoTest {

    @Test
    void deveProcessarBoleto() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Boleto");
        assertEquals("Boleto gerado e registrado", pagamento.processar());
    }

    @Test
    void deveCancelarBoleto() {
        IPagamento pagamento = PagamentoFactory.obterPagamento("Boleto");
        assertEquals("Boleto baixado/cancelado", pagamento.cancelar());
    }
}
