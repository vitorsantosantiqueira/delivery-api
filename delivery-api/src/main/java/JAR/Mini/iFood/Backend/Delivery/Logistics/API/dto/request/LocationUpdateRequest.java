package JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LocationUpdateRequest {

    @NotNull(message = "ID da entrega é obrigatório")
    private Long deliveryId;

    @NotNull(message = "Latitude é obrigatória")
    private Double latitude;

    @NotNull(message = "Longitude é obrigatória")
    private Double longitude;
}