package org.trabalhoFinal;

import java.util.Date;

public class Reserva {

    private int numero;
    private Hospede hospede;
    private IHospedagem hospedagem;
    private String reservadoPor;
    private int numeroHospedes;
    private Date dataCheckIn;
    private Date dataCheckOut;
    private String observacoes;

    public Reserva() {
        this.numero = 0;
        this.hospede = null;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Hospede getHospede() {
        return hospede;
    }

    public void setHospede(Hospede hospede) {
        this.hospede = hospede;
    }

    public IHospedagem getHospedagem() {
        return hospedagem;
    }

    public void setHospedagem(IHospedagem hospedagem) {
        this.hospedagem = hospedagem;
    }

    public String getReservadoPor() {
        return reservadoPor;
    }

    public void setReservadoPor(String reservadoPor) {
        this.reservadoPor = reservadoPor;
    }

    public int getNumeroHospedes() {
        return numeroHospedes;
    }

    public void setNumeroHospedes(int numeroHospedes) {
        this.numeroHospedes = numeroHospedes;
    }

    public Date getDataCheckIn() {
        return dataCheckIn;
    }

    public void setDataCheckIn(Date dataCheckIn) {
        this.dataCheckIn = dataCheckIn;
    }

    public Date getDataCheckOut() {
        return dataCheckOut;
    }

    public void setDataCheckOut(Date dataCheckOut) {
        this.dataCheckOut = dataCheckOut;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}