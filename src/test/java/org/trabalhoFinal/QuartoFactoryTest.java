package org.trabalhoFinal;

import org.junit.jupiter.api.Test;
import org.trabalhoFinal.quarto.IQuarto;
import org.trabalhoFinal.quarto.QuartoFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class QuartoFactoryTest {

    @Test
    void deveInstanciarQuartoStandard() {
        IQuarto quarto = QuartoFactory.obterQuarto("Standard");
        assertEquals("Quarto Standard reservado", quarto.reservar());
        assertEquals("Reserva do quarto Standard cancelada", quarto.cancelar());
        assertEquals(200.00, quarto.getPrecoBase());
    }

    @Test
    void deveInstanciarQuartoLuxo() {
        IQuarto quarto = QuartoFactory.obterQuarto("Luxo");
        assertEquals("Quarto Luxo reservado", quarto.reservar());
        assertEquals(400.00, quarto.getPrecoBase());
    }

    @Test
    void deveInstanciarQuartoFamilia() {
        IQuarto quarto = QuartoFactory.obterQuarto("Familia");
        assertEquals("Quarto familia reservado", quarto.reservar());
        assertEquals(350.00, quarto.getPrecoBase());
    }

    @Test
    void deveInstanciarQuartoChale() {
        IQuarto quarto = QuartoFactory.obterQuarto("Chale");
        assertEquals("Chalé reservado", quarto.reservar());
        assertEquals(500.00, quarto.getPrecoBase());
    }

    @Test
    void deveLancarExcecaoParaQuartoInexistente() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            QuartoFactory.obterQuarto("Presidencial");
        });
        assertEquals("Quarto inexistente", ex.getMessage());
    }
}