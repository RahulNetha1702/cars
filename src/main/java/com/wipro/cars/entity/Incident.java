package com.wipro.cars.entity;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "incidents")
public class Incident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int incidentId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private IncidentType incidentType;

    @Column(nullable = false)
    private LocalDate incidentDate;

    private double latitude;
    private double longitude;

    @Column(nullable = false, length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private IncidentStatus status;

    private Integer victimId;
    private Integer suspectId;
    private Integer officerId;
    private Integer agencyId;

    public Incident() {
    }

    public Incident(int incidentId, IncidentType incidentType, LocalDate incidentDate,
            double latitude, double longitude, String description, IncidentStatus status,
            Integer victimId, Integer suspectId, Integer officerId, Integer agencyId) {
        this.incidentId = incidentId;
        this.incidentType = incidentType;
        this.incidentDate = incidentDate;
        this.latitude = latitude;
        this.longitude = longitude;
        this.description = description;
        this.status = status;
        this.victimId = victimId;
        this.suspectId = suspectId;
        this.officerId = officerId;
        this.agencyId = agencyId;
    }

    public Incident(IncidentType incidentType, LocalDate incidentDate, double latitude,
            double longitude, String description, IncidentStatus status) {
        this(0, incidentType, incidentDate, latitude, longitude, description, status,
                null, null, null, null);
    }

    public int getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(int incidentId) {
        this.incidentId = incidentId;
    }

    public IncidentType getIncidentType() {
        return incidentType;
    }

    public void setIncidentType(IncidentType incidentType) {
        this.incidentType = incidentType;
    }

    public LocalDate getIncidentDate() {
        return incidentDate;
    }

    public void setIncidentDate(LocalDate incidentDate) {
        this.incidentDate = incidentDate;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public IncidentStatus getStatus() {
        return status;
    }

    public void setStatus(IncidentStatus status) {
        this.status = status;
    }

    public Integer getVictimId() {
        return victimId;
    }

    public void setVictimId(Integer victimId) {
        this.victimId = victimId;
    }

    public Integer getSuspectId() {
        return suspectId;
    }

    public void setSuspectId(Integer suspectId) {
        this.suspectId = suspectId;
    }

    public Integer getOfficerId() {
        return officerId;
    }

    public void setOfficerId(Integer officerId) {
        this.officerId = officerId;
    }

    public Integer getAgencyId() {
        return agencyId;
    }

    public void setAgencyId(Integer agencyId) {
        this.agencyId = agencyId;
    }

    @Override
    public String toString() {
        return "Incident{" +
                "incidentId=" + incidentId +
                ", incidentType=" + incidentType +
                ", incidentDate=" + incidentDate +
                ", location=(" + latitude + ", " + longitude + ")" +
                ", description='" + description + '\'' +
                ", status=" + status +
                ", officerId=" + officerId +
                ", agencyId=" + agencyId +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Incident incident)) {
            return false;
        }
        return incidentId == incident.incidentId
                && incidentType == incident.incidentType
                && Objects.equals(incidentDate, incident.incidentDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(incidentId, incidentType, incidentDate);
    }
}
