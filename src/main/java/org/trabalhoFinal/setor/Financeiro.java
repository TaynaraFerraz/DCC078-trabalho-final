package org.trabalhoFinal.setor;

public class Financeiro extends Setor {

    private Financeiro() {};
    private static Financeiro financeiro = new Financeiro();
    public static Financeiro getInstancia() { return financeiro; }
}