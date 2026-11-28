package org.trabalhoFinal.setor;

import org.trabalhoFinal.reserva.Reserva;

import java.util.ArrayList;
import java.util.List;

public abstract class Setor {

    private List<Reserva> reservasComPendencia = new ArrayList<Reserva>();

    public void addReservaPendente(Reserva reserva) {
        this.reservasComPendencia.add(reserva);
    }

    public boolean verificarReservaComPendencia(Reserva reserva) {
        return this.reservasComPendencia.contains(reserva);
    }
}