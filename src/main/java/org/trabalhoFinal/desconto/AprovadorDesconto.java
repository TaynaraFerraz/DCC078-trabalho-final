package org.trabalhoFinal.desconto;

public abstract class AprovadorDesconto {

    private AprovadorDesconto proximo;

    public AprovadorDesconto setProximo(AprovadorDesconto proximo) {
        this.proximo = proximo;
        return proximo;
    }

    protected abstract double getLimite();
    protected abstract String getCargo();

    public String aprovar(double percentual) {
        if (percentual < 0) {
            throw new IllegalArgumentException("Percentual de desconto inválido");
        }
        if (percentual <= getLimite()) {
            return "Desconto de " + percentual + "% aprovado por " + getCargo();
        }
        if (proximo == null) {
            return "Desconto de " + percentual + "% não aprovado";
        }
        return proximo.aprovar(percentual);
    }
}
