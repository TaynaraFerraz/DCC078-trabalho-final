package org.trabalhoFinal.preco;

import org.trabalhoFinal.reserva.Reserva;

public interface EstrategiaPreco {

    double calcular(double valorBase, Reserva reserva);
    String getNome();
}
