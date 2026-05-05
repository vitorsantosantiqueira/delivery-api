package JAR.Mini.iFood.Backend.Delivery.Logistics.API.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class FreteServiceTest {

    private final FreteService freteService = new FreteService();

    @Test
    void deveRetornarTaxaBaseParaDistanciaZero() {
        // Mesmo ponto → distância 0 → frete = R$5,00
        BigDecimal frete = freteService.calcularFrete(-23.55, -46.63, -23.55, -46.63);
        assertThat(frete).isEqualByComparingTo(new BigDecimal("5.00"));
    }

    @Test
    void deveCalcularFreteMaiorQueTaxaBase() {
        // Av. Paulista → Aeroporto de Guarulhos (~28 km) → frete > R$5,00
        BigDecimal frete = freteService.calcularFrete(
                -23.5613, -46.6565,
                -23.4356, -46.4731);
        assertThat(frete).isGreaterThan(new BigDecimal("5.00"));
    }

    @Test
    void deveCalcularDistanciaHaversineCorretamente() {
        // Av. Paulista → Guarulhos: distância esperada ~28–32 km
        double distancia = freteService.calcularDistanciaKm(
                -23.5613, -46.6565,
                -23.4356, -46.4731);
        assertThat(distancia).isBetween(25.0, 35.0);
    }

    @Test
    void freteDeveSerFormulaBaseMailsKm() {
        // Ponto com ~10 km → frete esperado ≈ R$5 + 10*2 = R$25
        double distancia = freteService.calcularDistanciaKm(
                -23.5505, -46.6333,
                -23.6273, -46.6583);
        BigDecimal frete = freteService.calcularFrete(
                -23.5505, -46.6333,
                -23.6273, -46.6583);
        double esperado = 5.0 + distancia * 2.0;
        assertThat(frete.doubleValue()).isCloseTo(esperado, org.assertj.core.data.Offset.offset(0.01));
    }
}