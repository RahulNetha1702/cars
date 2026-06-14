package com.wipro.cars.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import com.wipro.cars.entity.Incident;
import com.wipro.cars.entity.IncidentStatus;
import com.wipro.cars.entity.IncidentType;
import com.wipro.cars.entity.Report;
import com.wipro.cars.entity.ReportStatus;
import com.wipro.cars.exception.DatabaseOperationException;
import com.wipro.cars.util.DBConnection;
import com.wipro.myexceptions.IncidentNumberNotFoundException;

public class CrimeAnalysisServiceImpl implements ICrimeAnalysisService {
    private static Connection connection;

    public CrimeAnalysisServiceImpl() {
        connection = DBConnection.getConnection();
    }

    @Override
    public boolean createIncident(Incident incident) {
        validateIncident(incident);
        String sql = """
                INSERT INTO incidents (
                    incident_type, incident_date, latitude, longitude, description, status,
                    victim_id, suspect_id, officer_id, agency_id
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (PreparedStatement statement = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, incident.getIncidentType().name());
            statement.setDate(2, Date.valueOf(incident.getIncidentDate()));
            statement.setDouble(3, incident.getLatitude());
            statement.setDouble(4, incident.getLongitude());
            statement.setString(5, incident.getDescription());
            statement.setString(6, incident.getStatus().name());
            setNullableInteger(statement, 7, incident.getVictimId());
            setNullableInteger(statement, 8, incident.getSuspectId());
            setNullableInteger(statement, 9, incident.getOfficerId());
            setNullableInteger(statement, 10, incident.getAgencyId());

            boolean created = statement.executeUpdate() == 1;
            if (created) {
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        incident.setIncidentId(generatedKeys.getInt(1));
                    }
                }
                linkPrimaryParticipants(incident);
            }
            return created;
        } catch (SQLException exception) {
            throw new DatabaseOperationException("Unable to create incident.", exception);
        }
    }

    @Override
    public boolean updateIncidentStatus(IncidentStatus status, int incidentId)
            throws IncidentNumberNotFoundException {
        if (status == null) {
            throw new IllegalArgumentException("Incident status is required.");
        }
        String sql = "UPDATE incidents SET status = ? WHERE incident_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, status.name());
            statement.setInt(2, incidentId);
            if (statement.executeUpdate() == 0) {
                throw new IncidentNumberNotFoundException(incidentId);
            }
            return true;
        } catch (SQLException exception) {
            throw new DatabaseOperationException("Unable to update incident status.", exception);
        }
    }

    @Override
    public Collection<Incident> getIncidentsInDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be on or before end date.");
        }
        String sql = """
                SELECT * FROM incidents
                WHERE incident_date BETWEEN ? AND ?
                ORDER BY incident_date, incident_id
                """;
        List<Incident> incidents = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(startDate));
            statement.setDate(2, Date.valueOf(endDate));
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    incidents.add(mapIncident(resultSet));
                }
            }
            return incidents;
        } catch (SQLException exception) {
            throw new DatabaseOperationException("Unable to retrieve incidents by date.", exception);
        }
    }

    @Override
    public Collection<Incident> searchIncidents(IncidentType criteria) {
        if (criteria == null) {
            throw new IllegalArgumentException("Incident type is required.");
        }
        String sql = """
                SELECT * FROM incidents
                WHERE incident_type = ?
                ORDER BY incident_date DESC, incident_id DESC
                """;
        List<Incident> incidents = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, criteria.name());
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    incidents.add(mapIncident(resultSet));
                }
            }
            return incidents;
        } catch (SQLException exception) {
            throw new DatabaseOperationException("Unable to search incidents.", exception);
        }
    }

    @Override
    public Report generateIncidentReport(Incident incident)
            throws IncidentNumberNotFoundException {
        if (incident == null || incident.getIncidentId() <= 0) {
            throw new IncidentNumberNotFoundException("A saved incident is required.");
        }
        Incident storedIncident = getIncidentById(incident.getIncidentId())
                .orElseThrow(() -> new IncidentNumberNotFoundException(incident.getIncidentId()));

        String details = String.format(
                "Incident #%d | Type: %s | Date: %s | Status: %s | Location: %.7f, %.7f | %s",
                storedIncident.getIncidentId(),
                storedIncident.getIncidentType(),
                storedIncident.getIncidentDate(),
                storedIncident.getStatus(),
                storedIncident.getLatitude(),
                storedIncident.getLongitude(),
                storedIncident.getDescription());

        Report report = new Report(0, storedIncident.getIncidentId(),
                storedIncident.getOfficerId(), LocalDate.now(), details, ReportStatus.FINALIZED);
        String sql = """
                INSERT INTO reports (
                    incident_id, reporting_officer, report_date, report_details, status
                ) VALUES (?, ?, ?, ?, ?)
                """;
        try (PreparedStatement statement = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, report.getIncidentId());
            setNullableInteger(statement, 2, report.getReportingOfficerId());
            statement.setDate(3, Date.valueOf(report.getReportDate()));
            statement.setString(4, report.getReportDetails());
            statement.setString(5, report.getStatus().name());
            statement.executeUpdate();
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    report.setReportId(generatedKeys.getInt(1));
                }
            }
            return report;
        } catch (SQLException exception) {
            throw new DatabaseOperationException("Unable to generate incident report.", exception);
        }
    }

    @Override
    public Optional<Incident> getIncidentById(int incidentId) {
        String sql = "SELECT * FROM incidents WHERE incident_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, incidentId);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next()
                        ? Optional.of(mapIncident(resultSet))
                        : Optional.empty();
            }
        } catch (SQLException exception) {
            throw new DatabaseOperationException("Unable to retrieve incident.", exception);
        }
    }

    private static Incident mapIncident(ResultSet resultSet) throws SQLException {
        return new Incident(
                resultSet.getInt("incident_id"),
                IncidentType.valueOf(resultSet.getString("incident_type")),
                resultSet.getDate("incident_date").toLocalDate(),
                resultSet.getDouble("latitude"),
                resultSet.getDouble("longitude"),
                resultSet.getString("description"),
                IncidentStatus.valueOf(resultSet.getString("status")),
                getNullableInteger(resultSet, "victim_id"),
                getNullableInteger(resultSet, "suspect_id"),
                getNullableInteger(resultSet, "officer_id"),
                getNullableInteger(resultSet, "agency_id"));
    }

    private static Integer getNullableInteger(ResultSet resultSet, String column)
            throws SQLException {
        int value = resultSet.getInt(column);
        return resultSet.wasNull() ? null : value;
    }

    private static void setNullableInteger(PreparedStatement statement, int index, Integer value)
            throws SQLException {
        if (value == null) {
            statement.setNull(index, java.sql.Types.INTEGER);
        } else {
            statement.setInt(index, value);
        }
    }

    private static void validateIncident(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Incident is required.");
        }
        if (incident.getIncidentType() == null || incident.getIncidentDate() == null
                || incident.getStatus() == null) {
            throw new IllegalArgumentException("Type, date, and status are required.");
        }
        if (incident.getDescription() == null || incident.getDescription().isBlank()) {
            throw new IllegalArgumentException("Description is required.");
        }
        if (incident.getLatitude() < -90 || incident.getLatitude() > 90
                || incident.getLongitude() < -180 || incident.getLongitude() > 180) {
            throw new IllegalArgumentException("Latitude or longitude is outside its valid range.");
        }
    }

    private static void linkPrimaryParticipants(Incident incident) throws SQLException {
        if (incident.getVictimId() != null) {
            insertParticipantLink("incident_victims", "victim_id",
                    incident.getIncidentId(), incident.getVictimId());
        }
        if (incident.getSuspectId() != null) {
            insertParticipantLink("incident_suspects", "suspect_id",
                    incident.getIncidentId(), incident.getSuspectId());
        }
    }

    private static void insertParticipantLink(String table, String idColumn,
            int incidentId, int participantId) throws SQLException {
        String sql = "INSERT INTO " + table + " (incident_id, " + idColumn + ") VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, incidentId);
            statement.setInt(2, participantId);
            statement.executeUpdate();
        }
    }
}
