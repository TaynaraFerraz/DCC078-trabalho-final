package org.trabalhoFinal.desconto;

public class Diretor extends AprovadorDesconto {

    protected double getLimite() {
        return 30.0;
    }

    protected String getCargo() {
        return "Diretor";
    }
}
