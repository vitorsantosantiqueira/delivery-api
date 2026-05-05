package JAR.Mini.iFood.Backend.Delivery.Logistics.API.repository;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByClienteId(Long clienteId);
}