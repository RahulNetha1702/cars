package com.wipro.cars.service;

import java.time.LocalDate;
import java.util.List;

import com.wipro.cars.dto.CreateEvidenceRequest;
import com.wipro.cars.dto.CreateIncidentRequest;
import com.wipro.cars.entity.Evidence;
import com.wipro.cars.entity.Incident;
import com.wipro.cars.entity.IncidentStatus;
import com.wipro.cars.entity.IncidentType;
import com.wipro.cars.entity.Report;
import com.wipro.myexceptions.IncidentNumberNotFoundException;

public interface CrimeAnalysisService {
    Incident createIncident(CreateIncidentRequest request);

    Incident getIncident(int incidentId) throws IncidentNumberNotFoundException;

    List<Incident> searchIncidents(
            LocalDate startDate, LocalDate endDate, IncidentType incidentType);

    Incident updateIncidentStatus(int incidentId, IncidentStatus status)
            throws IncidentNumberNotFoundException;

    Report generateIncidentReport(int incidentId) throws IncidentNumberNotFoundException;

    List<Report> getIncidentReports(int incidentId) throws IncidentNumberNotFoundException;

    Evidence addEvidence(int incidentId, CreateEvidenceRequest request)
            throws IncidentNumberNotFoundException;

    List<Evidence> getEvidence(int incidentId) throws IncidentNumberNotFoundException;
}
