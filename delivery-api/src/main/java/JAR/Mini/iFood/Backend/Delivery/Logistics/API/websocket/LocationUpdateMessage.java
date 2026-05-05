package JAR.Mini.iFood.Backend.Delivery.Logistics.API.websocket;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LocationUpdateMessage {
    private Long   deliveryId;
    private Double latitude;
    private Double longitude;
}