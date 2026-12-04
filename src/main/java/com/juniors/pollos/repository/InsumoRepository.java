package com.juniors.pollos.repository;
import com.juniors.pollos.entity.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;
public interface InsumoRepository extends JpaRepository<Insumo, Integer> {}