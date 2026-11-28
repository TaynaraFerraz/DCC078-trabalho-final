package org.trabalhoFinal.servico;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.trabalhoFinal.reserva.Reserva;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CentralServicosTest {

    CentralServicos central;
    ServicoQuarto servico;

    @BeforeEach
    void setUp() {
        central = new CentralServicos();
        servico = new ServicoQuarto(new Reserva(), "Toalhas extras");
    }

    @Test
    void deveSolicitarServico() {
        Tarefa solicitarServico = new SolicitarServicoTarefa(servico);
        central.executarTarefa(solicitarServico);

        assertEquals("Serviço solicitado", servico.getSituacao());
    }

    @Test
    void deveCancelarServico() {
        Tarefa cancelarServico = new CancelarServicoTarefa(servico);
        central.executarTarefa(cancelarServico);

        assertEquals("Serviço cancelado", servico.getSituacao());
    }

    @Test
    void deveDesfazerCancelamentoServico() {
        Tarefa solicitarServico = new SolicitarServicoTarefa(servico);
        Tarefa cancelarServico = new CancelarServicoTarefa(servico);

        central.executarTarefa(solicitarServico);
        central.executarTarefa(cancelarServico);

        central.cancelarUltimaTarefa();

        assertEquals("Serviço solicitado", servico.getSituacao());
    }

    @Test
    void deveDesfazerSolicitacaoServico() {
        Tarefa solicitarServico = new SolicitarServicoTarefa(servico);
        central.executarTarefa(solicitarServico);

        central.cancelarUltimaTarefa();

        assertEquals("Serviço cancelado", servico.getSituacao());
    }
}