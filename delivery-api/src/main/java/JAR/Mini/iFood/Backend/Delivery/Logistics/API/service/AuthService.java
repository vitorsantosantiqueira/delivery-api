package JAR.Mini.iFood.Backend.Delivery.Logistics.API.service;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.LoginRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.RegisterRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response.AuthResponse;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.exception.BusinessException;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Usuario;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.repository.UsuarioRepository;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository    usuarioRepository;
    private final PasswordEncoder      passwordEncoder;
    private final JwtTokenProvider     jwtTokenProvider;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("E-mail já cadastrado: " + request.getEmail());
        }

        Usuario usuario = Usuario.builder()
                .nome(request.getNome())
                .email(request.getEmail())
                .senha(passwordEncoder.encode(request.getSenha()))
                .role(request.getRole())
                .build();

        usuarioRepository.save(usuario);
        return AuthResponse.builder().token(jwtTokenProvider.generateToken(usuario)).build();
    }

    public AuthResponse login(LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getSenha()));

        Usuario usuario = (Usuario) auth.getPrincipal();
        return AuthResponse.builder().token(jwtTokenProvider.generateToken(usuario)).build();
    }
}