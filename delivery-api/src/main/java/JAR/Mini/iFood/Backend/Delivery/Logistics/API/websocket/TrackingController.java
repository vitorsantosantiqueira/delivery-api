package JAR.Mini.iFood.Backend.Delivery.Logistics.API.websocket;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.LocationUpdateRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.service.EntregaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Slf4j
@Controller
@RequiredArgsConstructor
public class TrackingController {

    private final EntregaService entregaService;

    /**
     * Cliente envia: STOMP SEND /app/update-location
     * Sistema publica em:  /topic/delivery/{id}
     */
    @MessageMapping("/update-location")
    public void updateLocation(@Payload LocationUpdateMessage message) {
        log.info("WS location — entrega={} lat={} lng={}",
                message.getDeliveryId(), message.getLatitude(), message.getLongitude());

        LocationUpdateRequest request = new LocationUpdateRequest();
        request.setDeliveryId(message.getDeliveryId());
        request.setLatitude(message.getLatitude());
        request.setLongitude(message.getLongitude());

        entregaService.atualizarLocalizacao(request);
    }
}