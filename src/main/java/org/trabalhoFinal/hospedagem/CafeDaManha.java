package org.trabalhoFinal.hospedagem;

public class CafeDaManha extends HospedagemDecorator {

    public CafeDaManha(IHospedagem hospedagem) {
        super(hospedagem);
    }

    public double getValorAdicional() {
        return 80.00 * this.getDiarias();
    }

    public String getNomeServico() {
        return "Café da manhã";
    }
}