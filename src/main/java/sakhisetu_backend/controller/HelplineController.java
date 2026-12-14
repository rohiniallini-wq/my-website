
package sakhisetu_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sakhisetu_backend.entity.Helpline;
import sakhisetu_backend.repository.HelplineRepository;

import java.util.List;

@RestController
@RequestMapping("/api/helplines")
public class HelplineController {

    private final HelplineRepository helplineRepository;

    public HelplineController(HelplineRepository helplineRepository) {
        this.helplineRepository = helplineRepository;
    }

    @GetMapping
    public List<Helpline> getAllHelplines() {
        return helplineRepository.findAll();
    }
}
