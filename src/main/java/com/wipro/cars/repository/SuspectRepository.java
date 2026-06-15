package com.wipro.cars.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.cars.entity.Suspect;

public interface SuspectRepository extends JpaRepository<Suspect, Integer> {
}
