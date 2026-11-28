package org.trabalhoFinal.servico;

import org.trabalhoFinal.reserva.Reserva;

public class ServicoQuarto {

    private Reserva reserva;
    private String descricao;
    private String situacao;

    public ServicoQuarto(Reserva reserva, String descricao) {
        this.reserva = reserva;
        this.descricao = descricao;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getSituacao() {
        return situacao;
    }

    public void solicitarServico() {
        this.situacao = "Serviço solicitado";
    }

    public void cancelarServico() {
        this.situacao = "Serviço cancelado";
    }
}