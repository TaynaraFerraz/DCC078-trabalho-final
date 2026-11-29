package org.trabalhoFinal.desconto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AprovadorDescontoTest {

    AprovadorDesconto atendente;

    @BeforeEach
    void setUp() {
        atendente = new Atendente();
        atendente.setProximo(new Gerente()).setProximo(new Diretor());
    }

    @Test
    void deveAprovarDescontoPeloAtendente() {
        assertEquals("Desconto de 5.0% aprovado por Atendente", atendente.aprovar(5.0));
    }

    @Test
    void devePassarParaOGerente() {
        assertEquals("Desconto de 10.0% aprovado por Gerente", atendente.aprovar(10.0));
    }

    @Test
    void deveAprovarNoLimiteDoGerente() {
        assertEquals("Desconto de 15.0% aprovado por Gerente", atendente.aprovar(15.0));
    }

    @Test
    void devePassarParaODiretor() {
        assertEquals("Desconto de 25.0% aprovado por Diretor", atendente.aprovar(25.0));
    }

    @Test
    void naoDeveAprovarDescontoAcimaDoLimiteDoDiretor() {
        assertEquals("Desconto de 40.0% não aprovado", atendente.aprovar(40.0));
    }

    @Test
    void deveAprovarSemDesconto() {
        assertEquals("Desconto de 0.0% aprovado por Atendente", atendente.aprovar(0));
    }

    @Test
    void deveLancarExcecaoPercentualNegativo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            atendente.aprovar(-1);
        });
        assertEquals("Percentual de desconto inválido", ex.getMessage());
    }

    @Test
    void deveRecusarQuandoCadeiaNaoTemProximo() {
        AprovadorDesconto gerente = new Gerente();
        assertEquals("Desconto de 20.0% não aprovado", gerente.aprovar(20.0));
    }

    @Test
    void deveIniciarCadeiaPeloGerente() {
        AprovadorDesconto gerente = new Gerente();
        gerente.setProximo(new Diretor());
        assertEquals("Desconto de 3.0% aprovado por Gerente", gerente.aprovar(3.0));
    }
}
