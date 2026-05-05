package JAR.Mini.iFood.Backend.Delivery.Logistics.API.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class FreteService {

    private static final double EARTH_RADIUS_KM = 6371.0;
    private static final double TAXA_BASE       = 5.0;
    private static final double TAXA_POR_KM     = 2.0;

    /**
     * frete = R$5 + (distância_km × R$2)
     */
    public BigDecimal calcularFrete(double lat1, double lon1, double lat2, double lon2) {
        double distanciaKm = calcularDistanciaKm(lat1, lon1, lat2, lon2);
        double frete = TAXA_BASE + (distanciaKm * TAXA_POR_KM);
        return BigDecimal.valueOf(frete).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Fórmula de Haversine — distância em km entre dois pontos geográficos
     */
    public double calcularDistanciaKm(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_KM * c;
    }
}