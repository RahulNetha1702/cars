package com.wipro.cars.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.cars.entity.LawEnforcementAgency;

public interface LawEnforcementAgencyRepository
        extends JpaRepository<LawEnforcementAgency, Integer> {
}
