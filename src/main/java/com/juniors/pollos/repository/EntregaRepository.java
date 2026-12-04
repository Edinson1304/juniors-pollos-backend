package com.juniors.pollos.repository;
import com.juniors.pollos.entity.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EntregaRepository extends JpaRepository<Entrega, Integer> {
    List<Entrega> findByRepartidorIdEmpleado(Integer idRepartidor);
}