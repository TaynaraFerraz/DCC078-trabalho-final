package org.trabalhoFinal.desconto;

public class Gerente extends AprovadorDesconto {

    protected double getLimite() {
        return 15.0;
    }

    protected String getCargo() {
        return "Gerente";
    }
}
