package org.trabalhoFinal.reserva;

import org.junit.jupiter.api.Test;
import org.trabalhoFinal.setor.Recepcao;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReservaObserverTest {

    @Test
    void deveNotificarRecepcao() {
        Reserva reserva = new Reserva();
        reserva.setNumero(101);
        Recepcao recepcao = new Recepcao();
        recepcao.acompanhar(reserva);
        reserva.confirmar();
        assertEquals("Estado de reserva alterado: Reserva{numero=101, estado='Confirmada'}", recepcao.getUltimaNotificacao());
    }

    @Test
    void deveNotificarRecepcoes() {
        Reserva reserva = new Reserva();
        reserva.setNumero(101);
        Recepcao recepcao1 = new Recepcao();
        Recepcao recepcao2 = new Recepcao();
        recepcao1.acompanhar(reserva);
        recepcao2.acompanhar(reserva);
        reserva.cancelar();
        assertEquals("Estado de reserva alterado: Reserva{numero=101, estado='Cancelada'}", recepcao1.getUltimaNotificacao());
        assertEquals("Estado de reserva alterado: Reserva{numero=101, estado='Cancelada'}", recepcao2.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarSemAcompanhar() {
        Reserva reserva = new Reserva();
        reserva.setNumero(101);
        Recepcao recepcao = new Recepcao();
        reserva.confirmar();
        assertEquals(null, recepcao.getUltimaNotificacao());
    }

    @Test
    void deveNotificarApenasReservaAcompanhada() {
        Reserva reserva101 = new Reserva();
        reserva101.setNumero(101);
        Reserva reserva102 = new Reserva();
        reserva102.setNumero(102);
        Recepcao recepcao1 = new Recepcao();
        Recepcao recepcao2 = new Recepcao();
        recepcao1.acompanhar(reserva101);
        recepcao2.acompanhar(reserva102);
        reserva101.confirmar();
        assertEquals("Estado de reserva alterado: Reserva{numero=101, estado='Confirmada'}", recepcao1.getUltimaNotificacao());
        assertEquals(null, recepcao2.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarTransicaoInvalida() {
        Reserva reserva = new Reserva();
        reserva.setNumero(101);
        Recepcao recepcao = new Recepcao();
        recepcao.acompanhar(reserva);
        reserva.fazerCheckIn();
        assertEquals(null, recepcao.getUltimaNotificacao());
    }
}