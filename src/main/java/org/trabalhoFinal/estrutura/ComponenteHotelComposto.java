package org.trabalhoFinal.estrutura;

import java.util.ArrayList;
import java.util.List;

public abstract class ComponenteHotelComposto implements ComponenteHotel {

    private String nome;
    private List<ComponenteHotel> componentes = new ArrayList<ComponenteHotel>();

    public ComponenteHotelComposto(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void adicionar(ComponenteHotel componente) {
        this.componentes.add(componente);
    }

    public void remover(ComponenteHotel componente) {
        this.componentes.remove(componente);
    }

    public int contarQuartos() {
        int total = 0;
        for (ComponenteHotel componente : componentes) {
            total += componente.contarQuartos();
        }
        return total;
    }

    public double calcularDiariaTotal() {
        double total = 0;
        for (ComponenteHotel componente : componentes) {
            total += componente.calcularDiariaTotal();
        }
        return total;
    }

    public String listar(int nivel) {
        String texto = "  ".repeat(nivel) + getNome() + "\n";
        for (ComponenteHotel componente : componentes) {
            texto += componente.listar(nivel + 1);
        }
        return texto;
    }
}
