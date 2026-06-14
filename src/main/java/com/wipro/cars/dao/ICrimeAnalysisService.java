package com.wipro.cars.dao;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Optional;

import com.wipro.cars.entity.Incident;
import com.wipro.cars.entity.IncidentStatus;
import com.wipro.cars.entity.IncidentType;
import com.wipro.cars.entity.Report;
import com.wipro.myexceptions.IncidentNumberNotFoundException;

public interface ICrimeAnalysisService {
    boolean createIncident(Incident incident);

    boolean updateIncidentStatus(IncidentStatus status, int incidentId)
            throws IncidentNumberNotFoundException;

    Collection<Incident> getIncidentsInDateRange(LocalDate startDate, LocalDate endDate);

    Collection<Incident> searchIncidents(IncidentType criteria);

    Report generateIncidentReport(Incident incident) throws IncidentNumberNotFoundException;

    Optional<Incident> getIncidentById(int incidentId);
}
