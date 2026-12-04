package com.juniors.pollos.repository;
import com.juniors.pollos.entity.Pedido;
import com.juniors.pollos.entity.enums.EstadoPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
    List<Pedido> findByClienteIdClienteOrderByFechaPedidoDesc(Integer idCliente);
    List<Pedido> findByEstado(EstadoPedido estado);
}