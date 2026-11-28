package org.trabalhoFinal.quarto;

public class QuartoLuxo implements IQuarto {

    public String reservar() {
        return "Quarto Luxo reservado";
    }

    public String cancelar() {
        return "Reserva do quarto Luxo cancelada";
    }

    public double getPrecoBase() {
        return 400.00;
    }
}