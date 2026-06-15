package com.wipro.cars.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "evidence")
public class Evidence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int evidenceId;

    @Column(nullable = false, length = 1000)
    private String description;
    private String locationFound;
    private int incidentId;

    public Evidence() {
    }

    public Evidence(int evidenceId, String description, String locationFound, int incidentId) {
        this.evidenceId = evidenceId;
        this.description = description;
        this.locationFound = locationFound;
        this.incidentId = incidentId;
    }

    public int getEvidenceId() {
        return evidenceId;
    }

    public void setEvidenceId(int evidenceId) {
        this.evidenceId = evidenceId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocationFound() {
        return locationFound;
    }

    public void setLocationFound(String locationFound) {
        this.locationFound = locationFound;
    }

    public int getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(int incidentId) {
        this.incidentId = incidentId;
    }

    @Override
    public String toString() {
        return "Evidence{evidenceId=" + evidenceId + ", description='" + description
                + "', locationFound='" + locationFound + "', incidentId=" + incidentId + "}";
    }
}
