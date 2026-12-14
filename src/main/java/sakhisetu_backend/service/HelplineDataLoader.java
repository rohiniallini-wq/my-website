
package sakhisetu_backend.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import sakhisetu_backend.entity.Helpline;
import sakhisetu_backend.repository.HelplineRepository;

@Component
public class HelplineDataLoader implements CommandLineRunner {

    private final HelplineRepository helplineRepository;

    public HelplineDataLoader(HelplineRepository helplineRepository) {
        this.helplineRepository = helplineRepository;
    }

    @Override
    public void run(String... args) {

        addHelpline(
            "Emergency Helpline",
            "112",
            "Emergency assistance for police, fire and medical services.",
            "https://112.gov.in/"
        );

        addHelpline(
            "Women Helpline",
            "181",
            "Support and assistance for women experiencing violence or distress.",
            "https://www.wcd.gov.in/women/help"
        );

        addHelpline(
            "Child Helpline",
            "1098",
            "Emergency support and protection for children in need.",
            "https://www.wcd.gov.in/child/child-helpline"
        );

        addHelpline(
            "Cyber Crime Helpline",
            "1930",
            "Helpline for reporting cybercrime and financial cyber fraud.",
            "https://cybercrime.gov.in/"
        );

        addHelpline(
            "Legal Aid Helpline",
            "15100",
            "Contact for free legal aid and assistance.",
            "https://nalsa.gov.in/"
        );
    }

    private void addHelpline(
            String name,
            String number,
            String description,
            String website) {

        boolean exists = helplineRepository.findAll()
                .stream()
                .anyMatch(h -> h.getName().equalsIgnoreCase(name));

        if (!exists) {

            Helpline helpline = new Helpline();

            helpline.setName(name);
            helpline.setNumber(number);
            helpline.setDescription(description);
            helpline.setWebsite(website);

            helplineRepository.save(helpline);
        }
    }
}
