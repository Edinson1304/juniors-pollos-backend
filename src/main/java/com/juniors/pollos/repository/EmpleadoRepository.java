package com.juniors.pollos.repository;

import com.juniors.pollos.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {
    List<Empleado> findByActivoTrue();
    List<Empleado> findBySedeIdSede(Integer idSede);
    Optional<Empleado> findByCorreo(String correo);
}