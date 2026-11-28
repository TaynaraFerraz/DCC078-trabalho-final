package org.trabalhoFinal.reserva;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.trabalhoFinal.reserva.reservaEstado.*;

import static org.junit.jupiter.api.Assertions.*;

public class ReservaEstadoTest {

    Reserva reserva;

    @BeforeEach
    public void setUp() {
        reserva = new Reserva();
    }

    @Test
    public void deveIniciarReservaPendente() {
        assertEquals(ReservaEstadoPendente.getInstance(), reserva.getEstado());
    }

    // Reserva pendente

    @Test
    public void deveConfirmarReservaPendente() {
        reserva.setEstado(ReservaEstadoPendente.getInstance());
        assertTrue(reserva.confirmar());
        assertEquals(ReservaEstadoConfirmada.getInstance(), reserva.getEstado());
    }

    @Test
    public void naoDeveFazerCheckInReservaPendente() {
        reserva.setEstado(ReservaEstadoPendente.getInstance());
        assertFalse(reserva.fazerCheckIn());
    }

    @Test
    public void naoDeveFazerCheckOutReservaPendente() {
        reserva.setEstado(ReservaEstadoPendente.getInstance());
        assertFalse(reserva.fazerCheckOut());
    }

    @Test
    public void deveCancelarReservaPendente() {
        reserva.setEstado(ReservaEstadoPendente.getInstance());
        assertTrue(reserva.cancelar());
        assertEquals(ReservaEstadoCancelada.getInstance(), reserva.getEstado());
    }

    // Reserva confirmada

    @Test
    public void naoDeveConfirmarReservaConfirmada() {
        reserva.setEstado(ReservaEstadoConfirmada.getInstance());
        assertFalse(reserva.confirmar());
    }

    @Test
    public void deveFazerCheckInReservaConfirmada() {
        reserva.setEstado(ReservaEstadoConfirmada.getInstance());
        assertTrue(reserva.fazerCheckIn());
        assertEquals(ReservaEstadoCheckInRealizado.getInstance(), reserva.getEstado());
    }

    @Test
    public void naoDeveFazerCheckOutReservaConfirmada() {
        reserva.setEstado(ReservaEstadoConfirmada.getInstance());
        assertFalse(reserva.fazerCheckOut());
    }

    @Test
    public void deveCancelarReservaConfirmada() {
        reserva.setEstado(ReservaEstadoConfirmada.getInstance());
        assertTrue(reserva.cancelar());
        assertEquals(ReservaEstadoCancelada.getInstance(), reserva.getEstado());
    }

    // Reserva com check-in realizado

    @Test
    public void naoDeveConfirmarReservaCheckInRealizado() {
        reserva.setEstado(ReservaEstadoCheckInRealizado.getInstance());
        assertFalse(reserva.confirmar());
    }

    @Test
    public void naoDeveFazerCheckInReservaCheckInRealizado() {
        reserva.setEstado(ReservaEstadoCheckInRealizado.getInstance());
        assertFalse(reserva.fazerCheckIn());
    }

    @Test
    public void deveFazerCheckOutReservaCheckInRealizado() {
        reserva.setEstado(ReservaEstadoCheckInRealizado.getInstance());
        assertTrue(reserva.fazerCheckOut());
        assertEquals(ReservaEstadoCheckOutRealizado.getInstance(), reserva.getEstado());
    }

    @Test
    public void naoDeveCancelarReservaCheckInRealizado() {
        reserva.setEstado(ReservaEstadoCheckInRealizado.getInstance());
        assertFalse(reserva.cancelar());
    }

    // Reserva com check-out realizado

    @Test
    public void naoDeveConfirmarReservaCheckOutRealizado() {
        reserva.setEstado(ReservaEstadoCheckOutRealizado.getInstance());
        assertFalse(reserva.confirmar());
    }

    @Test
    public void naoDeveFazerCheckInReservaCheckOutRealizado() {
        reserva.setEstado(ReservaEstadoCheckOutRealizado.getInstance());
        assertFalse(reserva.fazerCheckIn());
    }

    @Test
    public void naoDeveFazerCheckOutReservaCheckOutRealizado() {
        reserva.setEstado(ReservaEstadoCheckOutRealizado.getInstance());
        assertFalse(reserva.fazerCheckOut());
    }

    @Test
    public void naoDeveCancelarReservaCheckOutRealizado() {
        reserva.setEstado(ReservaEstadoCheckOutRealizado.getInstance());
        assertFalse(reserva.cancelar());
    }

    // Reserva cancelada

    @Test
    public void naoDeveConfirmarReservaCancelada() {
        reserva.setEstado(ReservaEstadoCancelada.getInstance());
        assertFalse(reserva.confirmar());
    }

    @Test
    public void naoDeveFazerCheckInReservaCancelada() {
        reserva.setEstado(ReservaEstadoCancelada.getInstance());
        assertFalse(reserva.fazerCheckIn());
    }

    @Test
    public void naoDeveFazerCheckOutReservaCancelada() {
        reserva.setEstado(ReservaEstadoCancelada.getInstance());
        assertFalse(reserva.fazerCheckOut());
    }

    @Test
    public void naoDeveCancelarReservaCancelada() {
        reserva.setEstado(ReservaEstadoCancelada.getInstance());
        assertFalse(reserva.cancelar());
    }
}