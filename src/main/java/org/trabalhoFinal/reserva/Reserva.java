package org.trabalhoFinal.reserva;

import org.trabalhoFinal.Hospede;
import org.trabalhoFinal.hospedagem.IHospedagem;
import org.trabalhoFinal.preco.EstrategiaPreco;
import org.trabalhoFinal.reserva.reservaEstado.ReservaEstado;
import org.trabalhoFinal.reserva.reservaEstado.ReservaEstadoPendente;

import java.util.Date;
import java.util.Observable;

public class Reserva extends Observable {

    private int numero;
    private Hospede hospede;
    private IHospedagem hospedagem;
    private String reservadoPor;
    private int numeroHospedes;
    private Date dataCheckIn;
    private Date dataCheckOut;
    private String observacoes;
    private EstrategiaPreco estrategiaPreco;

    private ReservaEstado estado;

    public Reserva() {
        this.numero = 0;
        this.hospede = null;
        this.estado = ReservaEstadoPendente.getInstance();
    }

    // getters e setters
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

    public EstrategiaPreco getEstrategiaPreco() {
        return estrategiaPreco;
    }

    public void setEstrategiaPreco(EstrategiaPreco estrategiaPreco) {
        this.estrategiaPreco = estrategiaPreco;
    }

    public double getValorTotal() {
        double custo = hospedagem.getCusto();
        if (estrategiaPreco == null) {
            return custo;
        }
        return estrategiaPreco.calcular(custo, this);
    }

    // metodos do state
    public ReservaEstado getEstado() {
        return estado;
    }

    public void setEstado(ReservaEstado estado) {
        this.estado = estado;
        setChanged();
        notifyObservers();
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }

    public boolean confirmar() {
        return estado.confirmar(this);
    }

    public boolean fazerCheckIn() {
        return estado.fazerCheckIn(this);
    }

    public boolean fazerCheckOut() {
        return estado.fazerCheckOut(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "numero=" + numero +
                ", estado='" + estado.getEstado() + '\'' +
                '}';
    }
}