package JAR.Mini.iFood.Backend.Delivery.Logistics.API.service;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.LocationUpdateRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response.EntregaResponse;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.exception.BusinessException;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.exception.ResourceNotFoundException;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.*;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.repository.EntregaRepository;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.security.SecurityUtils;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.websocket.LocationUpdateMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EntregaService {

    private final EntregaRepository    entregaRepository;
    private final PedidoService        pedidoService;
    private final RotaSimulacaoService rotaSimulacaoService;
    private final SimpMessagingTemplate messagingTemplate;
    private final SecurityUtils        securityUtils;

    public EntregaResponse aceitar(Long pedidoId) {
        Usuario entregador = securityUtils.getAuthenticatedUser();

        if (entregador.getRole() != RoleName.ENTREGADOR) {
            throw new BusinessException("Apenas entregadores podem aceitar pedidos");
        }

        Pedido pedido = pedidoService.findEntityById(pedidoId);

        if (pedido.getStatus() != PedidoStatus.CRIADO
                && pedido.getStatus() != PedidoStatus.PREPARANDO) {
            throw new BusinessException("Pedido não está disponível para entrega");
        }

        if (entregaRepository.findByPedidoId(pedidoId).isPresent()) {
            throw new BusinessException("Pedido já possui entrega associada");
        }

        Entrega entrega = Entrega.builder()
                .pedido(pedido)
                .entregador(entregador)
                .status(EntregaStatus.EM_ANDAMENTO)
                .previsaoEntrega(LocalDateTime.now().plusMinutes(30))
                .latAtual(pedido.getEnderecoEntrega().getLatitude())
                .lngAtual(pedido.getEnderecoEntrega().getLongitude())
                .build();

        Entrega saved = entregaRepository.save(entrega);

        // Atualiza status do pedido
        pedido.setStatus(PedidoStatus.SAIU_PARA_ENTREGA);

        // Inicia simulação assíncrona de rota
        rotaSimulacaoService.simularMovimento(
                saved.getId(),
                -23.5613, -46.6565,
                pedido.getEnderecoEntrega().getLatitude(),
                pedido.getEnderecoEntrega().getLongitude());

        return EntregaResponse.fromEntity(saved);
    }

    public EntregaResponse atualizarLocalizacao(LocationUpdateRequest request) {
        Entrega entrega = findEntityById(request.getDeliveryId());

        entrega.setLatAtual(request.getLatitude());
        entrega.setLngAtual(request.getLongitude());
        entregaRepository.save(entrega);

        // Broadcast via WebSocket
        messagingTemplate.convertAndSend(
                "/topic/delivery/" + request.getDeliveryId(),
                new LocationUpdateMessage(request.getDeliveryId(),
                        request.getLatitude(), request.getLongitude()));

        return EntregaResponse.fromEntity(entrega);
    }

    public EntregaResponse buscarPorId(Long id) {
        return EntregaResponse.fromEntity(findEntityById(id));
    }

    public Entrega findEntityById(Long id) {
        return entregaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entrega", id));
    }
}