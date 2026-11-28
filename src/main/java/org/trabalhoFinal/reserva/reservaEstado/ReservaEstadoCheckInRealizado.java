package org.trabalhoFinal.reserva.reservaEstado;

import org.trabalhoFinal.reserva.Reserva;

public class ReservaEstadoCheckInRealizado extends ReservaEstado {

    private ReservaEstadoCheckInRealizado() {};
    private static ReservaEstadoCheckInRealizado instance = new ReservaEstadoCheckInRealizado();

    public static ReservaEstadoCheckInRealizado getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Check-in realizado";
    }

    public boolean fazerCheckOut(Reserva reserva) {
        reserva.setEstado(ReservaEstadoCheckOutRealizado.getInstance());
        return true;
    }
}