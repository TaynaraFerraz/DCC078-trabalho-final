package org.trabalhoFinal.pagamento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GatewayPagamentoTest {

    @Test
    void devePagarComPix() {
        GatewayPagamento gateway = new PixAdapter(new ApiPix(), "hotel@pix.com");
        assertTrue(gateway.pagar(800.00));
        assertEquals("PIX-hotel@pix.com-80000", gateway.getComprovante());
    }

    @Test
    void deveConverterValorParaCentavosNoPix() {
        GatewayPagamento gateway = new PixAdapter(new ApiPix(), "hotel@pix.com");
        gateway.pagar(10.99);
        assertEquals("PIX-hotel@pix.com-1099", gateway.getComprovante());
    }

    @Test
    void naoDevePagarPixSemChave() {
        GatewayPagamento gateway = new PixAdapter(new ApiPix(), "");
        assertFalse(gateway.pagar(800.00));
        assertNull(gateway.getComprovante());
    }

    @Test
    void naoDevePagarPixComValorZerado() {
        GatewayPagamento gateway = new PixAdapter(new ApiPix(), "hotel@pix.com");
        assertFalse(gateway.pagar(0));
    }

    @Test
    void devePagarComCartao() {
        GatewayPagamento gateway = new CartaoAdapter(new OperadoraCartao(), "1234567890123456", 3);
        assertTrue(gateway.pagar(800.00));
        assertEquals("AUT-1003", gateway.getComprovante());
    }

    @Test
    void naoDevePagarComCartaoInvalido() {
        GatewayPagamento gateway = new CartaoAdapter(new OperadoraCartao(), "1234", 1);
        assertFalse(gateway.pagar(800.00));
        assertNull(gateway.getComprovante());
    }

    @Test
    void naoDevePagarCartaoComParcelasInvalidas() {
        GatewayPagamento gateway = new CartaoAdapter(new OperadoraCartao(), "1234567890123456", 0);
        assertFalse(gateway.pagar(800.00));
    }

    @Test
    void deveUsarQualquerFormaDePagamentoPelaMesmaInterface() {
        GatewayPagamento[] gateways = {
                new PixAdapter(new ApiPix(), "hotel@pix.com"),
                new CartaoAdapter(new OperadoraCartao(), "1234567890123456", 1)
        };
        for (GatewayPagamento gateway : gateways) {
            assertTrue(gateway.pagar(150.00));
            assertNotNull(gateway.getComprovante());
        }
    }
}
