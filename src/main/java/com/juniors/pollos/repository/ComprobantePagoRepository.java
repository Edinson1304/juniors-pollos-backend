package com.juniors.pollos.repository;

import com.juniors.pollos.entity.ComprobantePago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ComprobantePagoRepository extends JpaRepository<ComprobantePago, Integer> {
    Optional<ComprobantePago> findByPedidoIdPedido(Integer idPedido);
    Optional<ComprobantePago> findTopBySerieOrderByCorrelativoDesc(String serie);
}