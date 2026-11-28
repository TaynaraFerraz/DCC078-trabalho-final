package org.trabalhoFinal.quarto;

public class QuartoFamilia implements IQuarto {

    public String reservar() {
        return "Quarto familia reservado";
    }

    public String cancelar() {
        return "Reserva do quarto familia cancelada";
    }

    public double getPrecoBase() {
        return 350.00;
    }
}
