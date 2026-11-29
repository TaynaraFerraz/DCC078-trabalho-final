package org.trabalhoFinal.desconto;

public class Atendente extends AprovadorDesconto {

    protected double getLimite() {
        return 5.0;
    }

    protected String getCargo() {
        return "Atendente";
    }
}
