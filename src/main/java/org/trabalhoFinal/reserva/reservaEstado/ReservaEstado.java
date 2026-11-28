package org.trabalhoFinal.reserva.reservaEstado;

import org.trabalhoFinal.reserva.Reserva;

public abstract class ReservaEstado {

    public abstract String getEstado();

    public boolean confirmar(Reserva reserva) {
        return false;
    }

    public boolean fazerCheckIn(Reserva reserva) {
        return false;
    }

    public boolean fazerCheckOut(Reserva reserva) {
        return false;
    }

    public boolean cancelar(Reserva reserva) {
        return false;
    }
}
