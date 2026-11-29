package org.trabalhoFinal.pagamento;

public interface GatewayPagamento {

    boolean pagar(double valor);
    String getComprovante();
}
