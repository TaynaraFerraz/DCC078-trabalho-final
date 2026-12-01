package org.trabalhoFinal.reserva;

import org.trabalhoFinal.ConfiguracaoHotel;
import org.trabalhoFinal.Hospede;
import org.trabalhoFinal.hospedagem.IHospedagem;
import org.trabalhoFinal.preco.EstrategiaPreco;

import java.util.Date;

public class ReservaBuilder {

    private Reserva reserva;

    public ReservaBuilder() {
        reserva = new Reserva();
        reserva.setReservadoPor(ConfiguracaoHotel.getInstance().getUsuarioLogado());
    }

    public Reserva build() {
        if (reserva.getNumero() == 0) {
            throw new IllegalArgumentException("Número da reserva inválido");
        }
        if (reserva.getHospede() == null) {
            throw new IllegalArgumentException("Hóspede não informado");
        }
        if (reserva.getHospedagem() == null) {
            throw new IllegalArgumentException("Hospedagem não informada");
        }
        if (reserva.getDataCheckIn() != null && reserva.getDataCheckOut() != null
                && reserva.getDataCheckOut().before(reserva.getDataCheckIn())) {
            throw new IllegalArgumentException("Período inválido");
        }
        return reserva;
    }

    public ReservaBuilder setNumero(int numero) {
        reserva.setNumero(numero);
        return this;
    }

    public ReservaBuilder setHospede(Hospede hospede) {
        reserva.setHospede(hospede);
        return this;
    }

    public ReservaBuilder setHospedagem(IHospedagem hospedagem) {
        reserva.setHospedagem(hospedagem);
        return this;
    }

    public ReservaBuilder setNumeroHospedes(int numeroHospedes) {
        reserva.setNumeroHospedes(numeroHospedes);
        return this;
    }

    public ReservaBuilder setDataCheckIn(Date dataCheckIn) {
        reserva.setDataCheckIn(dataCheckIn);
        return this;
    }

    public ReservaBuilder setDataCheckOut(Date dataCheckOut) {
        reserva.setDataCheckOut(dataCheckOut);
        return this;
    }

    public ReservaBuilder setObservacoes(String observacoes) {
        reserva.setObservacoes(observacoes);
        return this;
    }

    public ReservaBuilder setEstrategiaPreco(EstrategiaPreco estrategiaPreco) {
        reserva.setEstrategiaPreco(estrategiaPreco);
        return this;
    }
}