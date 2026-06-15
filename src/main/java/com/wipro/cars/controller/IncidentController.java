package com.wipro.cars.controller;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.wipro.cars.dto.CreateEvidenceRequest;
import com.wipro.cars.dto.CreateIncidentRequest;
import com.wipro.cars.dto.UpdateIncidentStatusRequest;
import com.wipro.cars.entity.Evidence;
import com.wipro.cars.entity.Incident;
import com.wipro.cars.entity.IncidentType;
import com.wipro.cars.entity.Report;
import com.wipro.cars.service.CrimeAnalysisService;
import com.wipro.myexceptions.IncidentNumberNotFoundException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/incidents")
@Tag(name = "Incidents", description = "Crime incident, evidence, and report operations")
public class IncidentController {
    private final CrimeAnalysisService crimeAnalysisService;

    public IncidentController(CrimeAnalysisService crimeAnalysisService) {
        this.crimeAnalysisService = crimeAnalysisService;
    }

    @PostMapping
    @Operation(summary = "Create a new incident")
    public ResponseEntity<Incident> createIncident(
            @Valid @RequestBody CreateIncidentRequest request) {
        Incident created = crimeAnalysisService.createIncident(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{incidentId}")
                .buildAndExpand(created.getIncidentId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/{incidentId}")
    @Operation(summary = "Get an incident by ID")
    public Incident getIncident(@PathVariable int incidentId)
            throws IncidentNumberNotFoundException {
        return crimeAnalysisService.getIncident(incidentId);
    }

    @GetMapping
    @Operation(summary = "Search incidents by optional date range and incident type")
    public List<Incident> searchIncidents(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate,
            @RequestParam(required = false) IncidentType incidentType) {
        return crimeAnalysisService.searchIncidents(startDate, endDate, incidentType);
    }

    @PatchMapping("/{incidentId}/status")
    @Operation(summary = "Update an incident status")
    public Incident updateIncidentStatus(
            @PathVariable int incidentId,
            @Valid @RequestBody UpdateIncidentStatusRequest request)
            throws IncidentNumberNotFoundException {
        return crimeAnalysisService.updateIncidentStatus(incidentId, request.status());
    }

    @PostMapping("/{incidentId}/reports")
    @Operation(summary = "Generate and save an incident report")
    public ResponseEntity<Report> generateIncidentReport(@PathVariable int incidentId)
            throws IncidentNumberNotFoundException {
        Report report = crimeAnalysisService.generateIncidentReport(incidentId);
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/incidents/{incidentId}/reports")
                .buildAndExpand(incidentId)
                .toUri();
        return ResponseEntity.created(location).body(report);
    }

    @GetMapping("/{incidentId}/reports")
    @Operation(summary = "List reports generated for an incident")
    public List<Report> getIncidentReports(@PathVariable int incidentId)
            throws IncidentNumberNotFoundException {
        return crimeAnalysisService.getIncidentReports(incidentId);
    }

    @PostMapping("/{incidentId}/evidence")
    @Operation(summary = "Add evidence to an incident")
    public ResponseEntity<Evidence> addEvidence(
            @PathVariable int incidentId,
            @Valid @RequestBody CreateEvidenceRequest request)
            throws IncidentNumberNotFoundException {
        Evidence evidence = crimeAnalysisService.addEvidence(incidentId, request);
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/incidents/{incidentId}/evidence")
                .buildAndExpand(incidentId)
                .toUri();
        return ResponseEntity.created(location).body(evidence);
    }

    @GetMapping("/{incidentId}/evidence")
    @Operation(summary = "List evidence linked to an incident")
    public List<Evidence> getEvidence(@PathVariable int incidentId)
            throws IncidentNumberNotFoundException {
        return crimeAnalysisService.getEvidence(incidentId);
    }
}
