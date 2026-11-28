package org.trabalhoFinal.hospedagem;

public class Spa extends HospedagemDecorator {

    public Spa(IHospedagem hospedagem) {
        super(hospedagem);
    }

    public double getValorAdicional() {
        return 60.00;
    }

    public String getNomeServico() {
        return "Spa";
    }
}
