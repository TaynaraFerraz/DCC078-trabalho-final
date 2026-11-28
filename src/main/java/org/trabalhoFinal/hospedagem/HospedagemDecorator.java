package org.trabalhoFinal.hospedagem;

public abstract class HospedagemDecorator implements IHospedagem {

    private IHospedagem hospedagem;

    public HospedagemDecorator(IHospedagem hospedagem) {
        this.hospedagem = hospedagem;
    }

    public IHospedagem getHospedagem() {
        return hospedagem;
    }

    public void setHospedagem(IHospedagem hospedagem) {
        this.hospedagem = hospedagem;
    }

    public int getDiarias() {
        return this.hospedagem.getDiarias();
    }

    public abstract double getValorAdicional();

    public double getCusto() {
        return this.hospedagem.getCusto() + this.getValorAdicional();
    }

    public abstract String getNomeServico();

    public String getDescricao() {
        return this.hospedagem.getDescricao() + " + " + this.getNomeServico();
    }
}
