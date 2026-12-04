package com.juniors.pollos.repository;
import com.juniors.pollos.entity.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PagoRepository extends JpaRepository<Pago, Integer> {
    List<Pago> findByPedidoIdPedido(Integer idPedido);
}