
package sakhisetu_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sakhisetu_backend.entity.State;
import sakhisetu_backend.repository.StateRepository;

import java.util.List;

@RestController
@RequestMapping("/api/states")
public class StateController {

    private final StateRepository stateRepository;

    public StateController(StateRepository stateRepository) {
        this.stateRepository = stateRepository;
    }

    @GetMapping
    public List<State> getAllStates() {
        return stateRepository.findAll();
    }
}
