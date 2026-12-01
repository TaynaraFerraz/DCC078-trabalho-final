package org.trabalhoFinal.estrutura;

import org.trabalhoFinal.quarto.IQuarto;

public class QuartoHotel implements ComponenteHotel {

    private int numero;
    private IQuarto quarto;

    public QuartoHotel(int numero, IQuarto quarto) {
        this.numero = numero;
        this.quarto = quarto;
    }

    public int getNumero() {
        return numero;
    }

    public IQuarto getQuarto() {
        return quarto;
    }

    public String getNome() {
        return "Quarto " + numero;
    }

    public int contarQuartos() {
        return 1;
    }

    public double calcularDiariaTotal() {
        return quarto.getPrecoBase();
    }

    public String listar(int nivel) {
        String tipo = quarto.getClass().getSimpleName().replace("Quarto", "");
        return "  ".repeat(nivel) + getNome() + " (" + tipo + ")\n";
    }
}
