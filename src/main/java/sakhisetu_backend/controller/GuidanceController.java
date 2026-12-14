
package sakhisetu_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sakhisetu_backend.entity.Guidance;
import sakhisetu_backend.service.GuidanceService;

import java.util.List;

@RestController
@RequestMapping("/api/guidance")
public class GuidanceController {

    private final GuidanceService guidanceService;

    public GuidanceController(GuidanceService guidanceService) {
        this.guidanceService = guidanceService;
    }

    @GetMapping
    public List<Guidance> getAllGuidance() {
        return guidanceService.getAllGuidance();
    }

    @GetMapping("/{code}")
    public Guidance getGuidanceByCode(@PathVariable String code) {
        return guidanceService.getGuidanceByCode(code)
                .orElse(null);
    }
}
