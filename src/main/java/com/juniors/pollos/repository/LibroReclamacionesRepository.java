package com.juniors.pollos.repository;

import com.juniors.pollos.entity.LibroReclamaciones;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LibroReclamacionesRepository extends JpaRepository<LibroReclamaciones, Integer> {
    Optional<LibroReclamaciones> findByCodigoReclamo(String codigoReclamo);
    Optional<LibroReclamaciones> findTopByOrderByIdReclamoDesc();
    List<LibroReclamaciones> findAllByOrderByFechaRegistroDesc();
}