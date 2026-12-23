package com.starcue.api.StarCueApi.spot.repository;

import com.starcue.api.StarCueApi.spot.domain.Spot;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpotRepository extends JpaRepository<Spot, Long> {
    List<Spot> findByRegionContainingIgnoreCase(String region);
    List<Spot> findByBortleScaleLessThanEqual(Integer maxBortleScale);
    List<Spot> findAllByOrderByIdDesc();
    List<Spot> findByRegionContainingIgnoreCaseOrderByIdDesc(String region);
}
