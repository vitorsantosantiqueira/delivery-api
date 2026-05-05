package JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.PedidoStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AtualizarStatusRequest {

    @NotNull(message = "Status é obrigatório")
    private PedidoStatus status;
}