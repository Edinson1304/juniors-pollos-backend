package com.juniors.pollos.repository;
import com.juniors.pollos.entity.PlatilloInsumo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PlatilloInsumoRepository extends JpaRepository<PlatilloInsumo, Integer> {
    List<PlatilloInsumo> findByPlatilloIdPlatillo(Integer idPlatillo);
}