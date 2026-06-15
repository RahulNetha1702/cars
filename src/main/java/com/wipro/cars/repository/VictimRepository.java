package com.wipro.cars.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.cars.entity.Victim;

public interface VictimRepository extends JpaRepository<Victim, Integer> {
}
