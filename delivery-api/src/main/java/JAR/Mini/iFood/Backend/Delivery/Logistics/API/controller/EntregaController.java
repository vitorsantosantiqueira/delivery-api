package JAR.Mini.iFood.Backend.Delivery.Logistics.API.controller;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.LocationUpdateRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response.EntregaResponse;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.service.EntregaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/deliveries")
@RequiredArgsConstructor
@Tag(name = "Entregas", description = "Gerenciamento de entregas e rastreamento")
@SecurityRequirement(name = "bearerAuth")
public class EntregaController {

    private final EntregaService entregaService;

    @PostMapping("/accept/{orderId}")
    @Operation(summary = "Entregador aceita um pedido — inicia simulação de rota")
    public ResponseEntity<EntregaResponse> aceitar(@PathVariable Long orderId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(entregaService.aceitar(orderId));
    }

    @PatchMapping("/location")
    @Operation(summary = "Atualizar localização do entregador (REST + broadcast WebSocket)")
    public ResponseEntity<EntregaResponse> atualizarLocalizacao(
            @Valid @RequestBody LocationUpdateRequest request) {
        return ResponseEntity.ok(entregaService.atualizarLocalizacao(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar entrega por ID")
    public ResponseEntity<EntregaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(entregaService.buscarPorId(id));
    }
}