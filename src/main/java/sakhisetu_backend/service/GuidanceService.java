
package sakhisetu_backend.service;

import org.springframework.stereotype.Service;

import sakhisetu_backend.entity.Guidance;
import sakhisetu_backend.repository.GuidanceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class GuidanceService {

    private final GuidanceRepository guidanceRepository;

    public GuidanceService(GuidanceRepository guidanceRepository) {
        this.guidanceRepository = guidanceRepository;
    }

    public List<Guidance> getAllGuidance() {
        return guidanceRepository.findAll();
    }

    public Optional<Guidance> getGuidanceByCode(String code) {
        return guidanceRepository.findByCode(code);
    }
}
