package org.trabalhoFinal.setor;

public class Lavanderia extends Setor {

    private Lavanderia() {};
    private static Lavanderia lavanderia = new Lavanderia();
    public static Lavanderia getInstancia() { return lavanderia; }
}