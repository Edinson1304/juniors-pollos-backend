package com.juniors.pollos.repository;

import com.juniors.pollos.entity.Promocion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface PromocionRepository extends JpaRepository<Promocion, Integer> {
    List<Promocion> findByFInicioLessThanEqualAndFFinGreaterThanEqual(LocalDate fecha1, LocalDate fecha2);
}