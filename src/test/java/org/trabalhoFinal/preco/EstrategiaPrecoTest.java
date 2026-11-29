package org.trabalhoFinal.preco;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.trabalhoFinal.Hospede;
import org.trabalhoFinal.hospedagem.HospedagemBasica;
import org.trabalhoFinal.hospedagem.Spa;
import org.trabalhoFinal.quarto.QuartoLuxo;
import org.trabalhoFinal.reserva.Reserva;
import org.trabalhoFinal.reserva.ReservaBuilder;

import static org.junit.jupiter.api.Assertions.*;

class EstrategiaPrecoTest {

    Hospede hospede;
    Reserva reserva;

    @BeforeEach
    void setUp() {
        hospede = new Hospede("12345678900", "Carlos");
        reserva = new ReservaBuilder()
                .setNumero(101)
                .setHospede(hospede)
                .setHospedagem(new HospedagemBasica(new QuartoLuxo(), 2))
                .build();
    }

    @Test
    void deveManterValorSemEstrategia() {
        assertEquals(800.00, reserva.getValorTotal(), 0.001);
    }

    @Test
    void deveCalcularAltaTemporada() {
        reserva.setEstrategiaPreco(new AltaTemporada());
        assertEquals(1040.00, reserva.getValorTotal(), 0.001);
    }

    @Test
    void deveCalcularBaixaTemporada() {
        reserva.setEstrategiaPreco(new BaixaTemporada());
        assertEquals(680.00, reserva.getValorTotal(), 0.001);
    }

    @Test
    void deveCalcularDescontoFidelidadeOuro() {
        hospede.setNivelFidelidade("OURO");
        reserva.setEstrategiaPreco(new DescontoFidelidade());
        assertEquals(720.00, reserva.getValorTotal(), 0.001);
    }

    @Test
    void deveCalcularDescontoFidelidadePrata() {
        hospede.setNivelFidelidade("PRATA");
        reserva.setEstrategiaPreco(new DescontoFidelidade());
        assertEquals(760.00, reserva.getValorTotal(), 0.001);
    }

    @Test
    void naoDeveDarDescontoParaHospedeSemNivel() {
        reserva.setEstrategiaPreco(new DescontoFidelidade());
        assertEquals(800.00, reserva.getValorTotal(), 0.001);
    }

    @Test
    void deveTrocarEstrategiaDaReserva() {
        reserva.setEstrategiaPreco(new AltaTemporada());
        assertEquals(1040.00, reserva.getValorTotal(), 0.001);
        reserva.setEstrategiaPreco(new BaixaTemporada());
        assertEquals(680.00, reserva.getValorTotal(), 0.001);
    }

    @Test
    void deveAplicarEstrategiaSobreServicosExtras() {
        Reserva comSpa = new ReservaBuilder()
                .setNumero(102)
                .setHospede(hospede)
                .setHospedagem(new Spa(new HospedagemBasica(new QuartoLuxo(), 2)))
                .setEstrategiaPreco(new AltaTemporada())
                .build();
        assertEquals(1118.00, comSpa.getValorTotal(), 0.001);
    }

    @Test
    void deveInformarNomeDasEstrategias() {
        assertEquals("Alta temporada", new AltaTemporada().getNome());
        assertEquals("Baixa temporada", new BaixaTemporada().getNome());
        assertEquals("Desconto fidelidade", new DescontoFidelidade().getNome());
    }
}
