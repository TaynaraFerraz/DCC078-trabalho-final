package org.trabalhoFinal.quarto;

public class QuartoFactory {

    public static IQuarto obterQuarto(String tipo) {
        Class classe = null;
        Object objeto = null;
        try {
            classe = Class.forName("org.trabalhoFinal.quarto.Quarto" + tipo);
            objeto = classe.newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Quarto inexistente");
        }
        if (!(objeto instanceof IQuarto)) {
            throw new IllegalArgumentException("Quarto inválido");
        }
        return (IQuarto) objeto;
    }
}
