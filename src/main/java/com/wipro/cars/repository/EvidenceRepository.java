package com.wipro.cars.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.cars.entity.Evidence;

public interface EvidenceRepository extends JpaRepository<Evidence, Integer> {
    List<Evidence> findByIncidentId(int incidentId);
}
