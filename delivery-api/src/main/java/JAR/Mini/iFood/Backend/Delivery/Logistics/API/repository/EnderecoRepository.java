package JAR.Mini.iFood.Backend.Delivery.Logistics.API.repository;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
    List<Endereco> findByUsuarioId(Long usuarioId);
}