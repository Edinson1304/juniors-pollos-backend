package com.juniors.pollos.repository;
import com.juniors.pollos.entity.ZonaDelivery;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ZonaDeliveryRepository extends JpaRepository<ZonaDelivery, Integer> {
    List<ZonaDelivery> findByActivaTrue();
}