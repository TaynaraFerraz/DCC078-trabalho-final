package org.trabalhoFinal;

import org.junit.jupiter.api.Test;
import org.trabalhoFinal.reserva.Reserva;
import org.trabalhoFinal.reserva.reservaEstado.ReservaEstadoCheckInRealizado;
import org.trabalhoFinal.reserva.reservaEstado.ReservaEstadoCheckOutRealizado;
import org.trabalhoFinal.setor.Financeiro;
import org.trabalhoFinal.setor.Lavanderia;
import org.trabalhoFinal.setor.Restaurante;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HotelFacadeTest {

    @Test
    void deveRetornarPendenciaFinanceiroCheckOut() {
        Reserva reserva = new Reserva();
        reserva.confirmar();
        reserva.fazerCheckIn();
        Financeiro.getInstancia().addReservaPendente(reserva);

        assertEquals(false, reserva.fazerCheckOut());
        assertEquals(ReservaEstadoCheckInRealizado.getInstance(), reserva.getEstado());
    }

    @Test
    void deveRetornarPendenciaRestauranteCheckOut() {
        Reserva reserva = new Reserva();
        reserva.confirmar();
        reserva.fazerCheckIn();
        Restaurante.getInstancia().addReservaPendente(reserva);

        assertEquals(false, reserva.fazerCheckOut());
        assertEquals(ReservaEstadoCheckInRealizado.getInstance(), reserva.getEstado());
    }

    @Test
    void deveRetornarPendenciaLavanderiaCheckOut() {
        Reserva reserva = new Reserva();
        reserva.confirmar();
        reserva.fazerCheckIn();
        Lavanderia.getInstancia().addReservaPendente(reserva);

        assertEquals(false, reserva.fazerCheckOut());
        assertEquals(ReservaEstadoCheckInRealizado.getInstance(), reserva.getEstado());
    }

    @Test
    void deveRealizarCheckOutSemPendencia() {
        Reserva reserva = new Reserva();
        reserva.confirmar();
        reserva.fazerCheckIn();

        assertEquals(true, reserva.fazerCheckOut());
        assertEquals(ReservaEstadoCheckOutRealizado.getInstance(), reserva.getEstado());
    }

    @Test
    void deveRealizarCheckOutAposQuitarPendencia() {
        Reserva reserva = new Reserva();
        reserva.setEstado(ReservaEstadoCheckInRealizado.getInstance());
        Financeiro.getInstancia().addReservaPendente(reserva);

        assertEquals(false, reserva.fazerCheckOut());

        Financeiro.getInstancia().removerReservaPendente(reserva);

        assertEquals(true, reserva.fazerCheckOut());
        assertEquals(ReservaEstadoCheckOutRealizado.getInstance(), reserva.getEstado());
    }
}