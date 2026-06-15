package com.wipro.cars.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wipro.cars.dto.CreateEvidenceRequest;
import com.wipro.cars.dto.CreateIncidentRequest;
import com.wipro.cars.entity.Evidence;
import com.wipro.cars.entity.Incident;
import com.wipro.cars.entity.IncidentStatus;
import com.wipro.cars.entity.IncidentType;
import com.wipro.cars.entity.Report;
import com.wipro.cars.entity.ReportStatus;
import com.wipro.cars.repository.EvidenceRepository;
import com.wipro.cars.repository.IncidentRepository;
import com.wipro.cars.repository.ReportRepository;
import com.wipro.myexceptions.IncidentNumberNotFoundException;

@Service
@Transactional
public class CrimeAnalysisServiceImpl implements CrimeAnalysisService {
    private final IncidentRepository incidentRepository;
    private final ReportRepository reportRepository;
    private final EvidenceRepository evidenceRepository;

    public CrimeAnalysisServiceImpl(
            IncidentRepository incidentRepository,
            ReportRepository reportRepository,
            EvidenceRepository evidenceRepository) {
        this.incidentRepository = incidentRepository;
        this.reportRepository = reportRepository;
        this.evidenceRepository = evidenceRepository;
    }

    @Override
    public Incident createIncident(CreateIncidentRequest request) {
        Incident incident = new Incident(
                0,
                request.incidentType(),
                request.incidentDate(),
                request.latitude(),
                request.longitude(),
                request.description().trim(),
                request.status(),
                request.victimId(),
                request.suspectId(),
                request.officerId(),
                request.agencyId());
        return incidentRepository.save(incident);
    }

    @Override
    @Transactional(readOnly = true)
    public Incident getIncident(int incidentId) throws IncidentNumberNotFoundException {
        return incidentRepository.findById(incidentId)
                .orElseThrow(() -> new IncidentNumberNotFoundException(incidentId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Incident> searchIncidents(
            LocalDate startDate, LocalDate endDate, IncidentType incidentType) {
        if ((startDate == null) != (endDate == null)) {
            throw new IllegalArgumentException(
                    "startDate and endDate must be supplied together.");
        }
        if (startDate != null && startDate.isAfter(endDate)) {
            throw new IllegalArgumentException(
                    "startDate must be on or before endDate.");
        }
        if (startDate != null && incidentType != null) {
            return incidentRepository
                    .findByIncidentDateBetweenAndIncidentTypeOrderByIncidentDateAsc(
                            startDate, endDate, incidentType);
        }
        if (startDate != null) {
            return incidentRepository.findByIncidentDateBetweenOrderByIncidentDateAsc(
                    startDate, endDate);
        }
        if (incidentType != null) {
            return incidentRepository.findByIncidentTypeOrderByIncidentDateDesc(incidentType);
        }
        return incidentRepository.findAll();
    }

    @Override
    public Incident updateIncidentStatus(int incidentId, IncidentStatus status)
            throws IncidentNumberNotFoundException {
        Incident incident = getIncident(incidentId);
        if (incident.getStatus() == IncidentStatus.CLOSED
                && status != IncidentStatus.CLOSED) {
            throw new IllegalArgumentException(
                    "A closed incident cannot be reopened.");
        }
        incident.setStatus(status);
        return incidentRepository.save(incident);
    }

    @Override
    public Report generateIncidentReport(int incidentId)
            throws IncidentNumberNotFoundException {
        Incident incident = getIncident(incidentId);
        String details = String.format(
                "Incident #%d | Type: %s | Date: %s | Status: %s | "
                        + "Location: %.7f, %.7f | %s",
                incident.getIncidentId(),
                incident.getIncidentType(),
                incident.getIncidentDate(),
                incident.getStatus(),
                incident.getLatitude(),
                incident.getLongitude(),
                incident.getDescription());
        Report report = new Report(
                0,
                incidentId,
                incident.getOfficerId(),
                LocalDate.now(),
                details,
                ReportStatus.FINALIZED);
        return reportRepository.save(report);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Report> getIncidentReports(int incidentId)
            throws IncidentNumberNotFoundException {
        getIncident(incidentId);
        return reportRepository.findByIncidentIdOrderByReportDateDesc(incidentId);
    }

    @Override
    public Evidence addEvidence(int incidentId, CreateEvidenceRequest request)
            throws IncidentNumberNotFoundException {
        getIncident(incidentId);
        return evidenceRepository.save(new Evidence(
                0,
                request.description().trim(),
                request.locationFound().trim(),
                incidentId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Evidence> getEvidence(int incidentId)
            throws IncidentNumberNotFoundException {
        getIncident(incidentId);
        return evidenceRepository.findByIncidentId(incidentId);
    }
}
