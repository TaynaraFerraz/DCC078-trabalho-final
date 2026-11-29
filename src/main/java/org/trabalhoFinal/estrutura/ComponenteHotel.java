package org.trabalhoFinal.estrutura;

public interface ComponenteHotel {

    String getNome();
    int contarQuartos();
    double calcularDiariaTotal();
    String listar(int nivel);
}
