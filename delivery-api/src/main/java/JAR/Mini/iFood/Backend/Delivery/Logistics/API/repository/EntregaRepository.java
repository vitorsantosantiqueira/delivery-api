package JAR.Mini.iFood.Backend.Delivery.Logistics.API.repository;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EntregaRepository extends JpaRepository<Entrega, Long> {
    List<Entrega> findByEntregadorId(Long entregadorId);
    Optional<Entrega> findByPedidoId(Long pedidoId);
}