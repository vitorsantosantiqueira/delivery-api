package JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Pedido;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.PedidoStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponse {
    private Long id;
    private UsuarioResponse cliente;
    private EnderecoResponse enderecoEntrega;
    private BigDecimal valorTotal;
    private BigDecimal frete;
    private PedidoStatus status;
    private LocalDateTime dataCriacao;

    public static PedidoResponse fromEntity(Pedido p) {
        return PedidoResponse.builder()
                .id(p.getId())
                .cliente(UsuarioResponse.fromEntity(p.getCliente()))
                .enderecoEntrega(EnderecoResponse.fromEntity(p.getEnderecoEntrega()))
                .valorTotal(p.getValorTotal())
                .frete(p.getFrete())
                .status(p.getStatus())
                .dataCriacao(p.getDataCriacao())
                .build();
    }
}