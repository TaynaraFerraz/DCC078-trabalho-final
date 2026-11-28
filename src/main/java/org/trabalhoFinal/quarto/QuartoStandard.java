package org.trabalhoFinal.quarto;

public class QuartoStandard implements IQuarto {

    public String reservar() {
        return "Quarto Standard reservado";
    }

    public String cancelar() {
        return "Reserva do quarto Standard cancelada";
    }

    public double getPrecoBase() {
        return 200.00;
    }
}