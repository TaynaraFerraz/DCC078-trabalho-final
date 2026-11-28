package org.trabalhoFinal.setor;

import org.trabalhoFinal.reserva.Reserva;

public class HotelFacade {

    public static boolean verificarPendenciasCheckOut(Reserva reserva) {
        if (Financeiro.getInstancia().verificarReservaComPendencia(reserva)) {
            return false;
        }
        if (Restaurante.getInstancia().verificarReservaComPendencia(reserva)) {
            return false;
        }
        if (Lavanderia.getInstancia().verificarReservaComPendencia(reserva)) {
            return false;
        }
        return true;
    }
}