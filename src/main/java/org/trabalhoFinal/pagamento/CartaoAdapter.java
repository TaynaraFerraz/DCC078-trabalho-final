package org.trabalhoFinal.pagamento;

public class CartaoAdapter implements GatewayPagamento {

    private OperadoraCartao operadora;
    private String numeroCartao;
    private int parcelas;
    private String comprovante;

    public CartaoAdapter(OperadoraCartao operadora, String numeroCartao, int parcelas) {
        this.operadora = operadora;
        this.numeroCartao = numeroCartao;
        this.parcelas = parcelas;
    }

    public boolean pagar(double valor) {
        int autorizacao = operadora.autorizar(numeroCartao, valor, parcelas);
        if (autorizacao == 0) {
            this.comprovante = null;
            return false;
        }
        this.comprovante = "AUT-" + autorizacao;
        return true;
    }

    public String getComprovante() {
        return this.comprovante;
    }
}
