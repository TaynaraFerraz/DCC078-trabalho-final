package org.trabalhoFinal.setor;

public class Restaurante extends Setor{

    private Restaurante() {};
    private static Restaurante restaurante = new Restaurante();
    public static Restaurante getInstancia() { return restaurante; }
}
