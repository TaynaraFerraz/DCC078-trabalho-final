package org.trabalhoFinal;

import org.junit.jupiter.api.Test;
import org.trabalhoFinal.hospedagem.*;
import org.trabalhoFinal.quarto.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HospedagemTest {

    // ==================== QUARTO STANDARD (R$ 200,00) ====================

    @Test
    void deveCalcularHospedagemStandardBasica() {
        IQuarto quarto = new QuartoStandard();
        IHospedagem hospedagem = new HospedagemBasica(quarto, 3);

        assertEquals(600.00, hospedagem.getCusto());
        assertEquals("Hospedagem Standard (3 diárias)", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemStandardComCafeDaManhaPorDiaria() {
        IQuarto quarto = new QuartoStandard();
        IHospedagem hospedagem = new CafeDaManha(new HospedagemBasica(quarto, 3));

        // 200 * 3 + 80 * 3 = 840.00
        assertEquals(840.00, hospedagem.getCusto());
        assertEquals("Hospedagem Standard (3 diárias) + Café da manhã", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemStandardComSpaTaxaUnica() {
        IQuarto quarto = new QuartoStandard();
        IHospedagem hospedagem = new Spa(new HospedagemBasica(quarto, 3));

        // 200 * 3 + 60 = 660.00
        assertEquals(660.00, hospedagem.getCusto());
        assertEquals("Hospedagem Standard (3 diárias) + Spa", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemStandardComLateCheckoutTaxaUnica() {
        IQuarto quarto = new QuartoStandard();
        IHospedagem hospedagem = new LateCheckout(new HospedagemBasica(quarto, 3));

        // 200 * 3 + 150 = 750.00
        assertEquals(750.00, hospedagem.getCusto());
        assertEquals("Hospedagem Standard (3 diárias) + Late checkout (saída tardia)", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemStandardComTodosOsDecorators() {
        IQuarto quarto = new QuartoStandard();
        IHospedagem hospedagem = new LateCheckout(new Spa(new CafeDaManha(new HospedagemBasica(quarto, 2))));

        // (200 * 2) + (80 * 2) + 60 + 150 = 770.00
        assertEquals(770.00, hospedagem.getCusto());
        assertEquals("Hospedagem Standard (2 diárias) + Café da manhã + Spa + Late checkout (saída tardia)", hospedagem.getDescricao());
    }

    // ==================== QUARTO FAMÍLIA (R$ 350,00) ====================

    @Test
    void deveCalcularHospedagemFamiliaBasica() {
        IQuarto quarto = new QuartoFamilia();
        IHospedagem hospedagem = new HospedagemBasica(quarto, 3);

        assertEquals(1050.00, hospedagem.getCusto());
        assertEquals("Hospedagem Familia (3 diárias)", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemFamiliaComCafeDaManhaPorDiaria() {
        IQuarto quarto = new QuartoFamilia();
        IHospedagem hospedagem = new CafeDaManha(new HospedagemBasica(quarto, 3));

        // 350 * 3 + 80 * 3 = 1290.00
        assertEquals(1290.00, hospedagem.getCusto());
        assertEquals("Hospedagem Familia (3 diárias) + Café da manhã", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemFamiliaComSpaTaxaUnica() {
        IQuarto quarto = new QuartoFamilia();
        IHospedagem hospedagem = new Spa(new HospedagemBasica(quarto, 3));

        // 350 * 3 + 60 = 1110.00
        assertEquals(1110.00, hospedagem.getCusto());
        assertEquals("Hospedagem Familia (3 diárias) + Spa", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemFamiliaComLateCheckoutTaxaUnica() {
        IQuarto quarto = new QuartoFamilia();
        IHospedagem hospedagem = new LateCheckout(new HospedagemBasica(quarto, 3));

        // 350 * 3 + 150 = 1200.00
        assertEquals(1200.00, hospedagem.getCusto());
        assertEquals("Hospedagem Familia (3 diárias) + Late checkout (saída tardia)", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemFamiliaComTodosOsDecorators() {
        IQuarto quarto = new QuartoFamilia();
        IHospedagem hospedagem = new LateCheckout(new Spa(new CafeDaManha(new HospedagemBasica(quarto, 2))));

        // (350 * 2) + (80 * 2) + 60 + 150 = 1070.00
        assertEquals(1070.00, hospedagem.getCusto());
        assertEquals("Hospedagem Familia (2 diárias) + Café da manhã + Spa + Late checkout (saída tardia)", hospedagem.getDescricao());
    }

    // ==================== QUARTO LUXO (R$ 400,00) ====================

    @Test
    void deveCalcularHospedagemLuxoBasica() {
        IQuarto quarto = new QuartoLuxo();
        IHospedagem hospedagem = new HospedagemBasica(quarto, 3);

        assertEquals(1200.00, hospedagem.getCusto());
        assertEquals("Hospedagem Luxo (3 diárias)", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemLuxoComCafeDaManhaPorDiaria() {
        IQuarto quarto = new QuartoLuxo();
        IHospedagem hospedagem = new CafeDaManha(new HospedagemBasica(quarto, 3));

        // 400 * 3 + 80 * 3 = 1440.00
        assertEquals(1440.00, hospedagem.getCusto());
        assertEquals("Hospedagem Luxo (3 diárias) + Café da manhã", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemLuxoComSpaTaxaUnica() {
        IQuarto quarto = new QuartoLuxo();
        IHospedagem hospedagem = new Spa(new HospedagemBasica(quarto, 3));

        // 400 * 3 + 60 = 1260.00
        assertEquals(1260.00, hospedagem.getCusto());
        assertEquals("Hospedagem Luxo (3 diárias) + Spa", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemLuxoComLateCheckoutTaxaUnica() {
        IQuarto quarto = new QuartoLuxo();
        IHospedagem hospedagem = new LateCheckout(new HospedagemBasica(quarto, 3));

        // 400 * 3 + 150 = 1350.00
        assertEquals(1350.00, hospedagem.getCusto());
        assertEquals("Hospedagem Luxo (3 diárias) + Late checkout (saída tardia)", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemLuxoComTodosOsDecorators() {
        IQuarto quarto = new QuartoLuxo();
        IHospedagem hospedagem = new LateCheckout(new Spa(new CafeDaManha(new HospedagemBasica(quarto, 2))));

        // (400 * 2) + (80 * 2) + 60 + 150 = 1170.00
        assertEquals(1170.00, hospedagem.getCusto());
        assertEquals("Hospedagem Luxo (2 diárias) + Café da manhã + Spa + Late checkout (saída tardia)", hospedagem.getDescricao());
    }

    // ==================== QUARTO CHALÉ (R$ 500,00) ====================

    @Test
    void deveCalcularHospedagemChaleBasica() {
        IQuarto quarto = new QuartoChale();
        IHospedagem hospedagem = new HospedagemBasica(quarto, 3);

        assertEquals(1500.00, hospedagem.getCusto());
        assertEquals("Hospedagem Chale (3 diárias)", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemChaleComCafeDaManhaPorDiaria() {
        IQuarto quarto = new QuartoChale();
        IHospedagem hospedagem = new CafeDaManha(new HospedagemBasica(quarto, 3));

        // 500 * 3 + 80 * 3 = 1740.00
        assertEquals(1740.00, hospedagem.getCusto());
        assertEquals("Hospedagem Chale (3 diárias) + Café da manhã", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemChaleComSpaTaxaUnica() {
        IQuarto quarto = new QuartoChale();
        IHospedagem hospedagem = new Spa(new HospedagemBasica(quarto, 3));

        // 500 * 3 + 60 = 1560.00
        assertEquals(1560.00, hospedagem.getCusto());
        assertEquals("Hospedagem Chale (3 diárias) + Spa", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemChaleComLateCheckoutTaxaUnica() {
        IQuarto quarto = new QuartoChale();
        IHospedagem hospedagem = new LateCheckout(new HospedagemBasica(quarto, 3));

        // 500 * 3 + 150 = 1650.00
        assertEquals(1650.00, hospedagem.getCusto());
        assertEquals("Hospedagem Chale (3 diárias) + Late checkout (saída tardia)", hospedagem.getDescricao());
    }

    @Test
    void deveCalcularHospedagemChaleComTodosOsDecorators() {
        IQuarto quarto = new QuartoChale();
        IHospedagem hospedagem = new LateCheckout(new Spa(new CafeDaManha(new HospedagemBasica(quarto, 2))));

        // (500 * 2) + (80 * 2) + 60 + 150 = 1370.00
        assertEquals(1370.00, hospedagem.getCusto());
        assertEquals("Hospedagem Chale (2 diárias) + Café da manhã + Spa + Late checkout (saída tardia)", hospedagem.getDescricao());
    }
}