package JAR.Mini.iFood.Backend.Delivery.Logistics.API.repository;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
}