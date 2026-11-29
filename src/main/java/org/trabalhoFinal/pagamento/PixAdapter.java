package org.trabalhoFinal.pagamento;

public class PixAdapter implements GatewayPagamento {

    private ApiPix api;
    private String chave;
    private String comprovante;

    public PixAdapter(ApiPix api, String chave) {
        this.api = api;
        this.chave = chave;
    }

    public boolean pagar(double valor) {
        long centavos = Math.round(valor * 100);
        this.comprovante = api.enviarPix(chave, centavos);
        return this.comprovante != null;
    }

    public String getComprovante() {
        return this.comprovante;
    }
}
