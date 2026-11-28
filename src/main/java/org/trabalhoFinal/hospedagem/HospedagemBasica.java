package org.trabalhoFinal.hospedagem;

import org.trabalhoFinal.quarto.IQuarto;

public class HospedagemBasica implements IHospedagem {

    private IQuarto quarto;
    private int diarias;

    public HospedagemBasica(IQuarto quarto, int diarias) {
        this.quarto = quarto;
        this.diarias = diarias;
    }

    public double getCusto() {
        return quarto.getPrecoBase() * diarias;
    }

    public String getDescricao() {
        String tipo = quarto.getClass().getSimpleName().replace("Quarto", "");
        return "Hospedagem " + tipo + " (" + diarias + " diárias)";
    }

    @Override
    public int getDiarias() {
        return this.diarias;
    }
}
