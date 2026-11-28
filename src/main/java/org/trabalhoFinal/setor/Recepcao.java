package org.trabalhoFinal.setor;

import org.trabalhoFinal.reserva.Reserva;

import java.util.Observable;
import java.util.Observer;

public class Recepcao implements Observer {

    private String ultimaNotificacao;

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void acompanhar(Reserva reserva) {
        reserva.addObserver(this);
    }

    public void update(Observable reserva, Object arg) {
        this.ultimaNotificacao = "Estado de reserva alterado: " + reserva.toString();
    }
}