package com.starcue.api.StarCueApi.spot.service;

import com.starcue.api.StarCueApi.spot.domain.Spot;
import com.starcue.api.StarCueApi.spot.dto.SpotResponse;
import com.starcue.api.StarCueApi.spot.repository.SpotRepository;
import com.starcue.api.StarCueApi.spot.exception.SpotNotFoundException;
import com.starcue.api.StarCueApi.spot.dto.SpotCreateRequest;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class SpotService {
    
    private final SpotRepository spotRepository;

    public SpotService(SpotRepository spotRepository) {
        this.spotRepository = spotRepository;
    }

/*     public List<SpotResponse> getAllSpots(String region) {
        List<Spot> spots = (region != null && !region.isBlank())
            ? spotRepository.findByRegionContainingIgnoreCase(region.trim())
            : spotRepository.findAll();
        
        
        return spots.stream()
                .map(SpotResponse::from)
                .toList();
    }
*/

    public List<SpotResponse> getAllSpots(String region) {
        List<Spot> spots = (region == null || region.isBlank())
        ? spotRepository.findAllByOrderByIdDesc()
        : spotRepository.findByRegionContainingIgnoreCaseOrderByIdDesc(region.trim());

        return spots.stream()
            .map(SpotResponse::from) // 기존 DTO 변환 메서드명에 맞게 조정
            .toList();
    }

    public SpotResponse getSpotById(Long id) {
        return spotRepository.findById(id)
        .map(SpotResponse::from)
        .orElseThrow(() -> new SpotNotFoundException("Spot not found: id=" + id));
    }

    @Transactional
    public SpotResponse create(SpotCreateRequest request) {
        Spot spot = Spot.from(request); // 또는 new Spot(...) / builder
        Spot saved = spotRepository.save(spot);
        return SpotResponse.from(saved);
    }

}
