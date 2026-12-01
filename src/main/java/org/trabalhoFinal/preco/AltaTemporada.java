package org.trabalhoFinal.preco;

import org.trabalhoFinal.reserva.Reserva;

public class AltaTemporada implements EstrategiaPreco {

    public double calcular(double valorBase, Reserva reserva) {
        return valorBase * 1.30;
    }

    public String getNome() {
        return "Alta temporada";
    }
}
