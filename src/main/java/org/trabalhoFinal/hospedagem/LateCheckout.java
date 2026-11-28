package org.trabalhoFinal.hospedagem;

public class LateCheckout extends HospedagemDecorator {

    public LateCheckout(IHospedagem hospedagem) {
        super(hospedagem);
    }

    public double getValorAdicional() {
        return 150.00;
    }

    public String getNomeServico() {
        return "Late checkout (saída tardia)";
    }
}
