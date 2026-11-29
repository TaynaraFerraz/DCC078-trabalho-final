package org.trabalhoFinal.preco;

import org.trabalhoFinal.reserva.Reserva;

public class BaixaTemporada implements EstrategiaPreco {

    public double calcular(double valorBase, Reserva reserva) {
        return valorBase * 0.85;
    }

    public String getNome() {
        return "Baixa temporada";
    }
}
