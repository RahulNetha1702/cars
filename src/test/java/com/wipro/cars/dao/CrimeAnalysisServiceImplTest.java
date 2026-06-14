package com.wipro.cars.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Collection;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.wipro.cars.entity.Incident;
import com.wipro.cars.entity.IncidentStatus;
import com.wipro.cars.entity.IncidentType;
import com.wipro.cars.entity.Report;
import com.wipro.cars.entity.ReportStatus;
import com.wipro.cars.util.DBConnection;
import com.wipro.myexceptions.IncidentNumberNotFoundException;

class CrimeAnalysisServiceImplTest {
    private ICrimeAnalysisService service;

    @BeforeEach
    void setUp() {
        System.setProperty("cars.db.url",
                "jdbc:h2:mem:cars_test_" + System.nanoTime() + ";DB_CLOSE_DELAY=-1");
        DBConnection.closeConnection();
        service = new CrimeAnalysisServiceImpl();
    }

    @AfterEach
    void tearDown() {
        DBConnection.closeConnection();
        System.clearProperty("cars.db.url");
    }

    @Test
    void createIncidentStoresAllProvidedAttributes() {
        Incident incident = new Incident(
                IncidentType.ROBBERY,
                LocalDate.of(2026, 5, 10),
                12.9352,
                77.6245,
                "Wallet taken at a market.",
                IncidentStatus.OPEN);
        incident.setOfficerId(1000);
        incident.setAgencyId(1000);

        assertTrue(service.createIncident(incident));
        assertTrue(incident.getIncidentId() > 0);

        Incident saved = service.getIncidentById(incident.getIncidentId()).orElseThrow();
        assertEquals(IncidentType.ROBBERY, saved.getIncidentType());
        assertEquals(LocalDate.of(2026, 5, 10), saved.getIncidentDate());
        assertEquals("Wallet taken at a market.", saved.getDescription());
        assertEquals(IncidentStatus.OPEN, saved.getStatus());
        assertEquals(1000, saved.getOfficerId());
    }

    @Test
    void updateIncidentStatusChangesStatus() throws IncidentNumberNotFoundException {
        Incident incident = createBasicIncident(IncidentType.ASSAULT, LocalDate.of(2026, 5, 11));

        assertTrue(service.updateIncidentStatus(
                IncidentStatus.UNDER_INVESTIGATION, incident.getIncidentId()));

        Incident updated = service.getIncidentById(incident.getIncidentId()).orElseThrow();
        assertEquals(IncidentStatus.UNDER_INVESTIGATION, updated.getStatus());
    }

    @Test
    void updateIncidentStatusRejectsUnknownIncident() {
        assertThrows(IncidentNumberNotFoundException.class,
                () -> service.updateIncidentStatus(IncidentStatus.CLOSED, 999_999));
    }

    @Test
    void findsIncidentsByDateRangeAndType() {
        createBasicIncident(IncidentType.FRAUD, LocalDate.of(2026, 4, 1));
        createBasicIncident(IncidentType.THEFT, LocalDate.of(2026, 4, 15));
        createBasicIncident(IncidentType.FRAUD, LocalDate.of(2026, 6, 1));

        Collection<Incident> aprilIncidents = service.getIncidentsInDateRange(
                LocalDate.of(2026, 4, 1), LocalDate.of(2026, 4, 30));
        Collection<Incident> fraudIncidents = service.searchIncidents(IncidentType.FRAUD);

        assertEquals(2, aprilIncidents.size());
        assertFalse(fraudIncidents.isEmpty());
        assertTrue(fraudIncidents.stream()
                .allMatch(incident -> incident.getIncidentType() == IncidentType.FRAUD));
    }

    @Test
    void generateIncidentReportPersistsAndReturnsReport()
            throws IncidentNumberNotFoundException {
        Incident incident = createBasicIncident(
                IncidentType.CYBERCRIME, LocalDate.of(2026, 5, 20));
        incident.setOfficerId(1000);

        Report report = service.generateIncidentReport(incident);

        assertTrue(report.getReportId() > 0);
        assertEquals(incident.getIncidentId(), report.getIncidentId());
        assertEquals(ReportStatus.FINALIZED, report.getStatus());
        assertNotNull(report.getReportDate());
        assertTrue(report.getReportDetails().contains("CYBERCRIME"));
    }

    private Incident createBasicIncident(IncidentType type, LocalDate date) {
        Incident incident = new Incident(
                type, date, 12.9716, 77.5946,
                "Test incident for automated verification.", IncidentStatus.OPEN);
        service.createIncident(incident);
        return incident;
    }
}
