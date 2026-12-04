package com.juniors.pollos.repository;
import com.juniors.pollos.entity.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface InventarioRepository extends JpaRepository<Inventario, Integer> {
    List<Inventario> findBySedeIdSede(Integer idSede);
    Optional<Inventario> findBySedeIdSedeAndInsumoIdInsumo(Integer idSede, Integer idInsumo);
}