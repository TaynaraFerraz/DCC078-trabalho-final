package org.trabalhoFinal;

public class QuartoChale implements IQuarto {

    public String reservar() {
        return "Chalé reservado";
    }

    public String cancelar() {
        return "Reserva do chalé cancelada";
    }

    public double getPrecoBase() {
        return 500.00;
    }
}
