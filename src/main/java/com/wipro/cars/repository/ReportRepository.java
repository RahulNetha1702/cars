package com.wipro.cars.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.cars.entity.Report;

public interface ReportRepository extends JpaRepository<Report, Integer> {
    List<Report> findByIncidentIdOrderByReportDateDesc(int incidentId);
}
