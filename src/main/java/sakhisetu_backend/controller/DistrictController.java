
package sakhisetu_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sakhisetu_backend.entity.District;
import sakhisetu_backend.repository.DistrictRepository;

import java.util.List;

@RestController
@RequestMapping("/api/states")
public class DistrictController {

    private final DistrictRepository districtRepository;

    public DistrictController(DistrictRepository districtRepository) {
        this.districtRepository = districtRepository;
    }

    @GetMapping("/{stateId}/districts")
    public List<District> getDistricts(@PathVariable int stateId) {
        return districtRepository.findByStateId(stateId);
    }
}
