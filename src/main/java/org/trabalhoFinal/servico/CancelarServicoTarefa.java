package org.trabalhoFinal.servico;

public class CancelarServicoTarefa implements Tarefa {

    private ServicoQuarto servico;

    public CancelarServicoTarefa(ServicoQuarto servico) {
        this.servico = servico;
    }

    public void executar() {
        this.servico.cancelarServico();
    }

    public void cancelar() {
        this.servico.solicitarServico();
    }
}