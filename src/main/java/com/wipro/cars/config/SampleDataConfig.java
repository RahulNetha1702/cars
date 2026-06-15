package com.wipro.cars.config;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.wipro.cars.entity.Incident;
import com.wipro.cars.entity.IncidentStatus;
import com.wipro.cars.entity.IncidentType;
import com.wipro.cars.entity.LawEnforcementAgency;
import com.wipro.cars.entity.Officer;
import com.wipro.cars.entity.Suspect;
import com.wipro.cars.entity.Victim;
import com.wipro.cars.repository.IncidentRepository;
import com.wipro.cars.repository.LawEnforcementAgencyRepository;
import com.wipro.cars.repository.OfficerRepository;
import com.wipro.cars.repository.SuspectRepository;
import com.wipro.cars.repository.VictimRepository;

@Configuration
public class SampleDataConfig {

    @Bean
    CommandLineRunner loadSampleData(
            LawEnforcementAgencyRepository agencyRepository,
            OfficerRepository officerRepository,
            VictimRepository victimRepository,
            SuspectRepository suspectRepository,
            IncidentRepository incidentRepository) {
        return args -> {
            if (incidentRepository.count() > 0) {
                return;
            }

            LawEnforcementAgency agency = agencyRepository.save(
                    new LawEnforcementAgency(
                            0,
                            "Central City Police Department",
                            "Central City",
                            "controlroom@ccpd.example"));
            Officer officer = officerRepository.save(
                    new Officer(
                            0,
                            "Aarav",
                            "Sharma",
                            "CCPD-1001",
                            "Inspector",
                            "aarav.sharma@ccpd.example",
                            agency.getAgencyId()));
            Victim victim = victimRepository.save(
                    new Victim(
                            0,
                            "Meera",
                            "Iyer",
                            LocalDate.of(1994, 6, 18),
                            "Female",
                            "+1-555-0111"));
            Suspect suspect = suspectRepository.save(
                    new Suspect(
                            0,
                            "Unknown",
                            "Suspect",
                            null,
                            "Unknown",
                            "Not available"));

            incidentRepository.save(new Incident(
                    0,
                    IncidentType.THEFT,
                    LocalDate.of(2026, 1, 15),
                    12.9715987,
                    77.5945627,
                    "Mobile phone reported stolen near the central bus station.",
                    IncidentStatus.UNDER_INVESTIGATION,
                    victim.getVictimId(),
                    suspect.getSuspectId(),
                    officer.getOfficerId(),
                    agency.getAgencyId()));
        };
    }
}
