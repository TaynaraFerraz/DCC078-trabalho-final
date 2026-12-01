package org.trabalhoFinal.estrutura;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.trabalhoFinal.quarto.QuartoFactory;
import org.trabalhoFinal.quarto.QuartoLuxo;
import org.trabalhoFinal.quarto.QuartoStandard;

import static org.junit.jupiter.api.Assertions.*;

class ComponenteHotelTest {

    Hotel hotel;
    Ala alaNorte;
    Ala alaSul;

    @BeforeEach
    void setUp() {
        hotel = new Hotel("Hotel Central");
        alaNorte = new Ala("Ala Norte");
        alaSul = new Ala("Ala Sul");
        alaNorte.adicionar(new QuartoHotel(101, new QuartoStandard()));
        alaNorte.adicionar(new QuartoHotel(102, QuartoFactory.obterQuarto("Luxo")));
        alaSul.adicionar(new QuartoHotel(201, new QuartoLuxo()));
        hotel.adicionar(alaNorte);
        hotel.adicionar(alaSul);
    }

    @Test
    void deveContarQuartoIndividual() {
        assertEquals(1, new QuartoHotel(101, new QuartoStandard()).contarQuartos());
    }

    @Test
    void deveContarQuartosDaAla() {
        assertEquals(2, alaNorte.contarQuartos());
        assertEquals(1, alaSul.contarQuartos());
    }

    @Test
    void deveContarQuartosDoHotel() {
        assertEquals(3, hotel.contarQuartos());
    }

    @Test
    void deveCalcularDiariaDoQuarto() {
        assertEquals(400.00, new QuartoHotel(102, new QuartoLuxo()).calcularDiariaTotal(), 0.001);
    }

    @Test
    void deveCalcularDiariaDaAlaEDoHotel() {
        double standard = new QuartoStandard().getPrecoBase();
        assertEquals(standard + 400.00, alaNorte.calcularDiariaTotal(), 0.001);
        assertEquals(standard + 800.00, hotel.calcularDiariaTotal(), 0.001);
    }

    @Test
    void deveAceitarAlaDentroDeAla() {
        Ala andar = new Ala("Andar 1");
        andar.adicionar(new QuartoHotel(301, new QuartoStandard()));
        alaSul.adicionar(andar);
        assertEquals(2, alaSul.contarQuartos());
        assertEquals(4, hotel.contarQuartos());
    }

    @Test
    void deveRemoverComponente() {
        hotel.remover(alaSul);
        assertEquals(2, hotel.contarQuartos());
    }

    @Test
    void deveAceitarHotelSemComponentes() {
        Hotel vazio = new Hotel("Hotel Vazio");
        assertEquals(0, vazio.contarQuartos());
        assertEquals(0.0, vazio.calcularDiariaTotal(), 0.001);
    }

    @Test
    void deveListarEstruturaDoHotel() {
        String esperado = "Hotel Central\n" +
                "  Ala Norte\n" +
                "    Quarto 101 (Standard)\n" +
                "    Quarto 102 (Luxo)\n" +
                "  Ala Sul\n" +
                "    Quarto 201 (Luxo)\n";
        assertEquals(esperado, hotel.listar(0));
    }

    @Test
    void deveInformarNomeEQuarto() {
        QuartoHotel quarto = new QuartoHotel(101, new QuartoStandard());
        assertEquals("Quarto 101", quarto.getNome());
        assertEquals(101, quarto.getNumero());
        assertEquals("Hotel Central", hotel.getNome());
    }
}
