package org.trabalhoFinal.reserva.reservaEstado;

import org.trabalhoFinal.reserva.Reserva;

public class ReservaEstadoPendente extends ReservaEstado {

    private static ReservaEstadoPendente instance = new ReservaEstadoPendente();

    ;
    private ReservaEstadoPendente() {
    }

    public static ReservaEstadoPendente getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Pendente";
    }

    public boolean confirmar(Reserva reserva) {
        reserva.setEstado(ReservaEstadoConfirmada.getInstance());
        return true;
    }

    public boolean cancelar(Reserva reserva) {
        reserva.setEstado(ReservaEstadoCancelada.getInstance());
        return true;
    }
}