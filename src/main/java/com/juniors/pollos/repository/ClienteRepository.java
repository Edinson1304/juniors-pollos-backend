package com.juniors.pollos.repository;

import com.juniors.pollos.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    Optional<Cliente> findByGmail(String gmail);
    boolean existsByGmail(String gmail);
}