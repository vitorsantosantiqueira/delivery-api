package JAR.Mini.iFood.Backend.Delivery.Logistics.API.controller;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.EnderecoRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response.EnderecoResponse;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.service.EnderecoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addresses")
@RequiredArgsConstructor
@Tag(name = "Endereços", description = "Gerenciamento de endereços")
@SecurityRequirement(name = "bearerAuth")
public class EnderecoController {

    private final EnderecoService enderecoService;

    @PostMapping
    @Operation(summary = "Cadastrar novo endereço")
    public ResponseEntity<EnderecoResponse> create(@Valid @RequestBody EnderecoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enderecoService.create(request));
    }

    @GetMapping
    @Operation(summary = "Listar meus endereços")
    public ResponseEntity<List<EnderecoResponse>> list() {
        return ResponseEntity.ok(enderecoService.listMyAddresses());
    }
}