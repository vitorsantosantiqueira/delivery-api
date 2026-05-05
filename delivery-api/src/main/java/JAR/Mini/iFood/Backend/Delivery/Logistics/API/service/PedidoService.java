package JAR.Mini.iFood.Backend.Delivery.Logistics.API.service;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.AtualizarStatusRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.CriarPedidoRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response.PedidoResponse;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.exception.BusinessException;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.exception.ResourceNotFoundException;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.*;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.repository.PedidoRepository;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository  pedidoRepository;
    private final EnderecoService   enderecoService;
    private final FreteService      freteService;
    private final SecurityUtils     securityUtils;

    public PedidoResponse criar(CriarPedidoRequest request) {
        Usuario  cliente         = securityUtils.getAuthenticatedUser();
        Endereco enderecoEntrega = enderecoService.findEntityById(request.getEnderecoEntregaId());

        // Origem padrão: Av. Paulista, São Paulo
        var frete = freteService.calcularFrete(
                -23.5613, -46.6565,
                enderecoEntrega.getLatitude(),
                enderecoEntrega.getLongitude());

        Pedido pedido = Pedido.builder()
                .cliente(cliente)
                .enderecoEntrega(enderecoEntrega)
                .valorTotal(request.getValorTotal())
                .frete(frete)
                .build();

        return PedidoResponse.fromEntity(pedidoRepository.save(pedido));
    }

    public PedidoResponse buscarPorId(Long id) {
        return PedidoResponse.fromEntity(findEntityById(id));
    }

    public List<PedidoResponse> listar() {
        Usuario usuario = securityUtils.getAuthenticatedUser();
        return pedidoRepository.findByClienteId(usuario.getId())
                .stream()
                .map(PedidoResponse::fromEntity)
                .toList();
    }

    public PedidoResponse atualizarStatus(Long id, AtualizarStatusRequest request) {
        Pedido pedido = findEntityById(id);
        validarTransicao(pedido.getStatus(), request.getStatus());
        pedido.setStatus(request.getStatus());
        return PedidoResponse.fromEntity(pedidoRepository.save(pedido));
    }

    public Pedido findEntityById(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido", id));
    }

    private void validarTransicao(PedidoStatus atual, PedidoStatus novo) {
        boolean valido = switch (atual) {
            case CRIADO            -> novo == PedidoStatus.PREPARANDO;
            case PREPARANDO        -> novo == PedidoStatus.SAIU_PARA_ENTREGA;
            case SAIU_PARA_ENTREGA -> novo == PedidoStatus.ENTREGUE;
            case ENTREGUE          -> false;
        };
        if (!valido) {
            throw new BusinessException("Transição de status inválida: " + atual + " → " + novo);
        }
    }
}