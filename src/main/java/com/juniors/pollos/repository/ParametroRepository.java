package com.juniors.pollos.repository;

import com.juniors.pollos.entity.Parametro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ParametroRepository extends JpaRepository<Parametro, Integer> {
    Optional<Parametro> findByClave(String clave);
}