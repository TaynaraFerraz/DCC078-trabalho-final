package org.trabalhoFinal.reserva.reservaEstado;

public class ReservaEstadoCheckOutRealizado extends ReservaEstado {

    private ReservaEstadoCheckOutRealizado() {};
    private static ReservaEstadoCheckOutRealizado instance = new ReservaEstadoCheckOutRealizado();

    public static ReservaEstadoCheckOutRealizado getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Check-out realizado";
    }
}