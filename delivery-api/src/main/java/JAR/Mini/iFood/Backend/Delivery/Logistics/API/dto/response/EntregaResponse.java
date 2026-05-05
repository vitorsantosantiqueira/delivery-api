package JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Entrega;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.EntregaStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EntregaResponse {
    private Long id;
    private PedidoResponse pedido;
    private UsuarioResponse entregador;
    private EntregaStatus status;
    private Double latAtual;
    private Double lngAtual;
    private LocalDateTime previsaoEntrega;

    public static EntregaResponse fromEntity(Entrega e) {
        return EntregaResponse.builder()
                .id(e.getId())
                .pedido(PedidoResponse.fromEntity(e.getPedido()))
                .entregador(UsuarioResponse.fromEntity(e.getEntregador()))
                .status(e.getStatus())
                .latAtual(e.getLatAtual())
                .lngAtual(e.getLngAtual())
                .previsaoEntrega(e.getPrevisaoEntrega())
                .build();
    }
}