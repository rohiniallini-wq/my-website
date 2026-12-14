
package sakhisetu_backend.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import sakhisetu_backend.entity.State;
import sakhisetu_backend.entity.District;
import sakhisetu_backend.repository.StateRepository;
import sakhisetu_backend.repository.DistrictRepository;

@Component
public class DistrictDataLoader implements CommandLineRunner {

    private final StateRepository stateRepository;
    private final DistrictRepository districtRepository;

    public DistrictDataLoader(
            StateRepository stateRepository,
            DistrictRepository districtRepository) {
        this.stateRepository = stateRepository;
        this.districtRepository = districtRepository;
    }

    @Override
    public void run(String... args) {

        State karnataka = stateRepository
                .findByNameIgnoreCase("Karnataka")
                .orElse(null);

        if (karnataka == null) {
            return;
        }

        String[] districts = {
            "Bagalkot",
            "Ballari",
            "Belagavi",
            "Bengaluru Rural",
            "Bengaluru Urban",
            "Bidar",
            "Chamarajanagar",
            "Chikkaballapura",
            "Chikkamagaluru",
            "Chitradurga",
            "Dakshina Kannada",
            "Davanagere",
            "Dharwad",
            "Gadag",
            "Hassan",
            "Haveri",
            "Kalaburagi",
            "Kodagu",
            "Kolar",
            "Koppal",
            "Mandya",
            "Mysuru",
            "Raichur",
            "Ramanagara",
            "Shivamogga",
            "Tumakuru",
            "Udupi",
            "Uttara Kannada",
            "Vijayanagara",
            "Vijayapura",
            "Yadgir"
        };

        for (String name : districts) {

            boolean exists = districtRepository.findByStateId(
                karnataka.getId()
            ).stream().anyMatch(d ->
                d.getName().equalsIgnoreCase(name)
            );

            if (!exists) {
                District district = new District();
                district.setName(name);
                district.setState(karnataka);

                districtRepository.save(district);
            }
        }
    }
}
