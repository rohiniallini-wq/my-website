
package sakhisetu_backend.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import sakhisetu_backend.entity.State;
import sakhisetu_backend.repository.StateRepository;

@Component
public class StateDataLoader implements CommandLineRunner {

    private final StateRepository stateRepository;

    public StateDataLoader(StateRepository stateRepository) {
        this.stateRepository = stateRepository;
    }

    @Override
    public void run(String... args) {

        String[] states = {
            "Andhra Pradesh",
            "Arunachal Pradesh",
            "Assam",
            "Bihar",
            "Chhattisgarh",
            "Goa",
            "Gujarat",
            "Haryana",
            "Himachal Pradesh",
            "Jharkhand",
            "Karnataka",
            "Kerala",
            "Madhya Pradesh",
            "Maharashtra",
            "Manipur",
            "Meghalaya",
            "Mizoram",
            "Nagaland",
            "Odisha",
            "Punjab",
            "Rajasthan",
            "Sikkim",
            "Tamil Nadu",
            "Telangana",
            "Tripura",
            "Uttar Pradesh",
            "Uttarakhand",
            "West Bengal",
            "Andaman and Nicobar Islands",
            "Chandigarh",
            "Dadra and Nagar Haveli and Daman and Diu",
            "Delhi",
            "Jammu and Kashmir",
            "Ladakh",
            "Lakshadweep",
            "Puducherry"
        };

        for (String name : states) {

            if (stateRepository.findByNameIgnoreCase(name).isEmpty()) {

                State state = new State();
                state.setName(name);

                stateRepository.save(state);
            }
        }
    }
}
