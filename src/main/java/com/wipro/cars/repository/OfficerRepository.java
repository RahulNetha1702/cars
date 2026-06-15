package com.wipro.cars.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.cars.entity.Officer;

public interface OfficerRepository extends JpaRepository<Officer, Integer> {
}
