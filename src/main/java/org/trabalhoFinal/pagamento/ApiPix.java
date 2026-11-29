package org.trabalhoFinal.pagamento;

public class ApiPix {

    public String enviarPix(String chave, long centavos) {
        if (chave == null || chave.equals("") || centavos <= 0) {
            return null;
        }
        return "PIX-" + chave + "-" + centavos;
    }
}
