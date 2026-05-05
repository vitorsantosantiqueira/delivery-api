package JAR.Mini.iFood.Backend.Delivery.Logistics.API.security;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Usuario;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {

    public Usuario getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new IllegalStateException("Nenhum usuário autenticado no contexto");
        }
        return (Usuario) auth.getPrincipal();
    }
}