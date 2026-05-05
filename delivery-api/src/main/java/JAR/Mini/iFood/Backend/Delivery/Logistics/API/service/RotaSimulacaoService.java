package JAR.Mini.iFood.Backend.Delivery.Logistics.API.service;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Entrega;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.repository.EntregaRepository;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.websocket.LocationUpdateMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RotaSimulacaoService {

    private final EntregaRepository    entregaRepository;
    private final SimpMessagingTemplate messagingTemplate;

    /**
     * Gera N pontos intermediários entre origem e destino (interpolação linear)
     */
    public List<double[]> gerarPontosIntermediarios(double latOrigem, double lonOrigem,
                                                    double latDestino, double lonDestino,
                                                    int numeroPontos) {
        List<double[]> pontos = new ArrayList<>();
        for (int i = 0; i <= numeroPontos; i++) {
            double fator = (double) i / numeroPontos;
            double lat   = latOrigem  + fator * (latDestino  - latOrigem);
            double lon   = lonOrigem  + fator * (lonDestino  - lonOrigem);
            pontos.add(new double[]{lat, lon});
        }
        return pontos;
    }

    /**
     * Simula o movimento do entregador publicando atualizações via WebSocket
     * a cada 2 segundos (execução assíncrona).
     */
    @Async
    public void simularMovimento(Long entregaId,
                                 double latOrigem, double lonOrigem,
                                 double latDestino, double lonDestino) {

        List<double[]> pontos = gerarPontosIntermediarios(
                latOrigem, lonOrigem, latDestino, lonDestino, 10);

        for (double[] ponto : pontos) {
            try {
                Thread.sleep(2000);

                Entrega entrega = entregaRepository.findById(entregaId).orElse(null);
                if (entrega == null) break;

                entrega.setLatAtual(ponto[0]);
                entrega.setLngAtual(ponto[1]);
                entregaRepository.save(entrega);

                messagingTemplate.convertAndSend(
                        "/topic/delivery/" + entregaId,
                        new LocationUpdateMessage(entregaId, ponto[0], ponto[1]));

                log.info("Simulação entrega {}: lat={}, lng={}", entregaId, ponto[0], ponto[1]);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.warn("Simulação interrompida para entrega {}", entregaId);
                break;
            }
        }
    }
}