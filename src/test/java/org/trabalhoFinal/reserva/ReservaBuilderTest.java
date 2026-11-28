package org.trabalhoFinal.reserva;

import org.junit.jupiter.api.Test;
import org.trabalhoFinal.ConfiguracaoHotel;
import org.trabalhoFinal.Hospede;
import org.trabalhoFinal.hospedagem.CafeDaManha;
import org.trabalhoFinal.hospedagem.HospedagemBasica;
import org.trabalhoFinal.hospedagem.IHospedagem;
import org.trabalhoFinal.hospedagem.Spa;
import org.trabalhoFinal.quarto.IQuarto;
import org.trabalhoFinal.quarto.QuartoFactory;
import org.trabalhoFinal.quarto.QuartoStandard;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class ReservaBuilderTest {

    @Test
    void deveLancarExcecaoReservaSemNumero() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            new ReservaBuilder()
                    .setHospede(new Hospede("12345678900", "Carlos"))
                    .setHospedagem(new HospedagemBasica(new QuartoStandard(), 1))
                    .build();
        });
        assertEquals("Número da reserva inválido", ex.getMessage());
    }

    @Test
    void deveLancarExcecaoReservaSemHospede() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            new ReservaBuilder()
                    .setNumero(101)
                    .setHospedagem(new HospedagemBasica(new QuartoStandard(), 1))
                    .build();
        });
        assertEquals("Hóspede não informado", ex.getMessage());
    }

    @Test
    void deveLancarExcecaoReservaSemHospedagem() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            new ReservaBuilder()
                    .setNumero(101)
                    .setHospede(new Hospede("12345678900", "Carlos"))
                    .build();
        });
        assertEquals("Hospedagem não informada", ex.getMessage());
    }

    @Test
    void deveLancarExcecaoPeriodoInvalido() {
        Date hoje = new Date();
        Date ontem = new Date(hoje.getTime() - 86400000L);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            new ReservaBuilder()
                    .setNumero(101)
                    .setHospede(new Hospede("12345678900", "Carlos"))
                    .setHospedagem(new HospedagemBasica(new QuartoStandard(), 1))
                    .setDataCheckIn(hoje)
                    .setDataCheckOut(ontem)
                    .build();
        });
        assertEquals("Período inválido", ex.getMessage());
    }

    @Test
    void deveConstruirReservaCompleta() {
        // 1. Singleton
        ConfiguracaoHotel.getInstance().setUsuarioLogado("recepcao.joao");

        // 2. Factory
        IQuarto quarto = QuartoFactory.obterQuarto("Chale");

        // 3. Decorator
        IHospedagem hospedagem = new CafeDaManha(new Spa(new HospedagemBasica(quarto, 2)));

        // 4. Builder
        Hospede hospede = new Hospede("98765432100", "Fernanda Lima");
        Date checkIn = new Date();
        Date checkOut = new Date(checkIn.getTime() + (2 * 86400000L));

        Reserva reserva = new ReservaBuilder()
                .setNumero(202)
                .setHospede(hospede)
                .setHospedagem(hospedagem)
                .setNumeroHospedes(2)
                .setDataCheckIn(checkIn)
                .setDataCheckOut(checkOut)
                .setObservacoes("Chegada prevista às 15h")
                .build();

        assertNotNull(reserva);
        assertEquals(202, reserva.getNumero());
        assertEquals("Fernanda Lima", reserva.getHospede().getNome());
        assertEquals("recepcao.joao", reserva.getReservadoPor());
        assertEquals(1220.00, reserva.getHospedagem().getCusto());
        assertEquals("Hospedagem Chale (2 diárias) + Spa + Café da manhã", reserva.getHospedagem().getDescricao());
    }
}
