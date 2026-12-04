package com.juniors.pollos.repository;

import com.juniors.pollos.entity.CategoriaPlatillo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoriaPlatilloRepository extends JpaRepository<CategoriaPlatillo, Integer> {
    List<CategoriaPlatillo> findByActivoTrue();
}