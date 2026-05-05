package JAR.Mini.iFood.Backend.Delivery.Logistics.API.controller;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.LoginRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.RegisterRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response.AuthResponse;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticação", description = "Registro e login de usuários")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Registrar novo usuário")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/login")
    @Operation(summary = "Login — retorna JWT")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}