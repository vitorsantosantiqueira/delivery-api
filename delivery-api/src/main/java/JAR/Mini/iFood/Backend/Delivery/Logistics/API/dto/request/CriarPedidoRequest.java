package JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CriarPedidoRequest {

    @NotNull(message = "Endereço de entrega é obrigatório")
    private Long enderecoEntregaId;

    @NotNull(message = "Valor total é obrigatório")
    @Positive(message = "Valor total deve ser positivo")
    private BigDecimal valorTotal;
}