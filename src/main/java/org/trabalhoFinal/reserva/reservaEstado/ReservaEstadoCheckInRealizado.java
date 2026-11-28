package org.trabalhoFinal.reserva.reservaEstado;

import org.trabalhoFinal.reserva.Reserva;
import org.trabalhoFinal.setor.HotelFacade;

public class ReservaEstadoCheckInRealizado extends ReservaEstado {

    private ReservaEstadoCheckInRealizado() {};
    private static ReservaEstadoCheckInRealizado instance = new ReservaEstadoCheckInRealizado();
    public static ReservaEstadoCheckInRealizado getInstance() { return instance; }

    public String getEstado() {
        return "Check-in realizado";
    }

    public boolean fazerCheckOut(Reserva reserva) {
        if (!HotelFacade.verificarPendenciasCheckOut(reserva)) {
            return false;
        }
        reserva.setEstado(ReservaEstadoCheckOutRealizado.getInstance());
        return true;
    }
}