package com.wipro.cars.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.cars.entity.Incident;
import com.wipro.cars.entity.IncidentType;

public interface IncidentRepository extends JpaRepository<Incident, Integer> {
    List<Incident> findByIncidentDateBetweenOrderByIncidentDateAsc(
            LocalDate startDate, LocalDate endDate);

    List<Incident> findByIncidentTypeOrderByIncidentDateDesc(IncidentType incidentType);

    List<Incident> findByIncidentDateBetweenAndIncidentTypeOrderByIncidentDateAsc(
            LocalDate startDate, LocalDate endDate, IncidentType incidentType);
}
