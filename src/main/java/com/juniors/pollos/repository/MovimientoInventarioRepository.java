package com.juniors.pollos.repository;
import com.juniors.pollos.entity.MovimientoInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Integer> {
    List<MovimientoInventario> findByInventarioIdInventarioOrderByFechaMovimientoDesc(Integer idInventario);
}