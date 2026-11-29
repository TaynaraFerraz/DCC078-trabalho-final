package org.trabalhoFinal.pagamento;

public class OperadoraCartao {

    public int autorizar(String numeroCartao, double valor, int parcelas) {
        if (numeroCartao == null || numeroCartao.length() != 16 || valor <= 0 || parcelas < 1) {
            return 0;
        }
        return 1000 + parcelas;
    }
}
