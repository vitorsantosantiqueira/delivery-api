package JAR.Mini.iFood.Backend.Delivery.Logistics.API.service;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response.UsuarioResponse;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.exception.ResourceNotFoundException;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Usuario;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.repository.UsuarioRepository;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final SecurityUtils     securityUtils;

    public UsuarioResponse getMe() {
        return UsuarioResponse.fromEntity(securityUtils.getAuthenticatedUser());
    }

    public UsuarioResponse getById(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário", id));
        return UsuarioResponse.fromEntity(usuario);
    }
}