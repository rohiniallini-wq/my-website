
package sakhisetu_backend.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import sakhisetu_backend.entity.Guidance;
import sakhisetu_backend.repository.GuidanceRepository;

@Component
public class GuidanceDataLoader implements CommandLineRunner {

    private final GuidanceRepository guidanceRepository;

    public GuidanceDataLoader(GuidanceRepository guidanceRepository) {
        this.guidanceRepository = guidanceRepository;
    }

    @Override
    public void run(String... args) {

        addGuidance("DV", "Domestic violence",
                "Information about protection and support options for domestic violence.",
                "Protection of Women from Domestic Violence Act, 2005",
                "If you are in immediate danger, move to a safer place if possible and contact emergency services. Preserve any evidence only if it is safe to do so. You may seek help from a trusted person or an appropriate support organization.");

        addGuidance("DOWRY", "Dowry harassment",
                "Information about support channels for dowry harassment.",
                "Dowry Prohibition Act, 1961; BNS 2023 (as applicable)",
                "If you face dowry-related threats or harassment, consider keeping records of messages and incidents when safe. You can seek assistance from the police, legal services, or a trusted support organization.");

        addGuidance("POSH", "Sexual harassment at workplace",
                "Information about workplace complaint mechanisms.",
                "Sexual Harassment of Women at Workplace (Prevention, Prohibition and Redressal) Act, 2013",
                "You may approach the Internal Committee at your workplace, where one is required, or the appropriate Local Committee. Keep relevant messages or records if safe. You may also seek independent legal advice.");

        addGuidance("ASSAULT", "Sexual assault / rape",
                "Emergency and official support information.",
                "Bharatiya Nyaya Sanhita, 2023",
                "Your safety and medical care come first. If you are in immediate danger, contact emergency services. You can seek medical assistance and report the incident to the police. You deserve support and should not be blamed for what happened.");

        addGuidance("CHILD_MARRIAGE", "Child marriage",
                "Information about authorities who can help prevent child marriage.",
                "Prohibition of Child Marriage Act, 2006",
                "If a child is at risk of forced or early marriage, contact the appropriate local authorities or Child Helpline. If there is immediate danger, contact emergency services. Do not confront anyone if doing so could put the child at greater risk.");

        addGuidance("CYBER", "Cyber harassment",
                "Information about cyber harassment and official cybercrime channels.",
                "Information Technology Act, 2000; BNS 2023 (as applicable)",
                "Save screenshots, messages, URLs and other evidence when safe. Avoid responding to threats or sharing additional personal information. You can report cybercrime through the official National Cyber Crime Reporting Portal.");

    }

    private void addGuidance(String code, String name,
                             String description, String law,
                             String detailedGuidance) {

        if (guidanceRepository.findByCode(code).isEmpty()) {

            Guidance guidance = new Guidance();

            guidance.setCode(code);
            guidance.setName(name);
            guidance.setDescription(description);
            guidance.setLaw(law);
            guidance.setDetailedGuidance(detailedGuidance);

            guidanceRepository.save(guidance);
        }
    }
}

