package com.wipro.cars.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "incident_reports")
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int reportId;
    private int incidentId;
    private Integer reportingOfficerId;
    @Column(nullable = false)
    private LocalDate reportDate;

    @Column(nullable = false, length = 2000)
    private String reportDetails;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ReportStatus status;

    public Report() {
    }

    public Report(int reportId, int incidentId, Integer reportingOfficerId,
            LocalDate reportDate, String reportDetails, ReportStatus status) {
        this.reportId = reportId;
        this.incidentId = incidentId;
        this.reportingOfficerId = reportingOfficerId;
        this.reportDate = reportDate;
        this.reportDetails = reportDetails;
        this.status = status;
    }

    public int getReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    public int getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(int incidentId) {
        this.incidentId = incidentId;
    }

    public Integer getReportingOfficerId() {
        return reportingOfficerId;
    }

    public void setReportingOfficerId(Integer reportingOfficerId) {
        this.reportingOfficerId = reportingOfficerId;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public String getReportDetails() {
        return reportDetails;
    }

    public void setReportDetails(String reportDetails) {
        this.reportDetails = reportDetails;
    }

    public ReportStatus getStatus() {
        return status;
    }

    public void setStatus(ReportStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Report{reportId=" + reportId + ", incidentId=" + incidentId
                + ", reportingOfficerId=" + reportingOfficerId + ", reportDate=" + reportDate
                + ", status=" + status + ", reportDetails='" + reportDetails + "'}";
    }
}
