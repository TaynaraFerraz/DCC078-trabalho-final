package org.trabalhoFinal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ConfiguracaoHotelTest {

    @Test
    public void deveRetornarNomeHotel() {
        ConfiguracaoHotel.getInstance().setNomeHotel("Pousada Serra Azul");
        assertEquals("Pousada Serra Azul", ConfiguracaoHotel.getInstance().getNomeHotel());
    }

    @Test
    public void deveRetornarUsuarioLogado() {
        ConfiguracaoHotel.getInstance().setUsuarioLogado("Usuario 1");
        assertEquals("Usuario 1", ConfiguracaoHotel.getInstance().getUsuarioLogado());
    }

    @Test
    public void deveRetornarHorarioCheckIn() {
        ConfiguracaoHotel.getInstance().setHorarioCheckIn("14:00");
        assertEquals("14:00", ConfiguracaoHotel.getInstance().getHorarioCheckIn());
    }

    @Test
    public void deveRetornarHorarioCheckOut() {
        ConfiguracaoHotel.getInstance().setHorarioCheckOut("12:00");
        assertEquals("12:00", ConfiguracaoHotel.getInstance().getHorarioCheckOut());
    }

    @Test
    public void deveRetornarMesmaInstancia() {
        assertSame(ConfiguracaoHotel.getInstance(), ConfiguracaoHotel.getInstance());
    }
}