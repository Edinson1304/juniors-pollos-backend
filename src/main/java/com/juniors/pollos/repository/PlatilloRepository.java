package com.juniors.pollos.repository;

import com.juniors.pollos.entity.Platillo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlatilloRepository extends JpaRepository<Platillo, Integer> {
    List<Platillo> findByDisponibilidadTrue();
    List<Platillo> findByCategoriaIdCategoriaAndDisponibilidadTrue(Integer idCategoria);
}