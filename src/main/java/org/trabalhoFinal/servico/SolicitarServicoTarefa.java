package org.trabalhoFinal.servico;

public class SolicitarServicoTarefa implements Tarefa {

    private ServicoQuarto servico;

    public SolicitarServicoTarefa(ServicoQuarto servico) {
        this.servico = servico;
    }

    public void executar() {
        this.servico.solicitarServico();
    }

    public void cancelar() {
        this.servico.cancelarServico();
    }
}