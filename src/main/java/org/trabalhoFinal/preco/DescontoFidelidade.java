package org.trabalhoFinal.preco;

import org.trabalhoFinal.reserva.Reserva;

public class DescontoFidelidade implements EstrategiaPreco {

    public double calcular(double valorBase, Reserva reserva) {
        String nivel = reserva.getHospede().getNivelFidelidade();
        if ("OURO".equals(nivel)) {
            return valorBase * 0.90;
        }
        if ("PRATA".equals(nivel)) {
            return valorBase * 0.95;
        }
        return valorBase;
    }

    public String getNome() {
        return "Desconto fidelidade";
    }
}
