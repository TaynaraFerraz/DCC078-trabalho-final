package org.trabalhoFinal.reserva.reservaEstado;

import org.trabalhoFinal.reserva.Reserva;

public class ReservaEstadoConfirmada extends ReservaEstado {

    private ReservaEstadoConfirmada() {}
    private static ReservaEstadoConfirmada instance = new ReservaEstadoConfirmada();
    public static ReservaEstadoConfirmada getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Confirmada";
    }

    public boolean fazerCheckIn(Reserva reserva) {
        reserva.setEstado(ReservaEstadoCheckInRealizado.getInstance());
        return true;
    }

    public boolean cancelar(Reserva reserva) {
        reserva.setEstado(ReservaEstadoCancelada.getInstance());
        return true;
    }
}