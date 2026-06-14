package com.wipro.cars.main;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Collection;
import java.util.Scanner;

import com.wipro.cars.dao.CrimeAnalysisServiceImpl;
import com.wipro.cars.dao.ICrimeAnalysisService;
import com.wipro.cars.entity.Incident;
import com.wipro.cars.entity.IncidentStatus;
import com.wipro.cars.entity.IncidentType;
import com.wipro.cars.entity.Report;
import com.wipro.cars.exception.DatabaseOperationException;
import com.wipro.cars.util.DBConnection;
import com.wipro.myexceptions.IncidentNumberNotFoundException;

public final class MainModule {
    private MainModule() {
    }

    public static void main(String[] args) {
        ICrimeAnalysisService service;
        try {
            service = new CrimeAnalysisServiceImpl();
        } catch (DatabaseOperationException exception) {
            System.err.println("Application startup failed: " + exception.getMessage());
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            System.out.println("Crime Analysis and Reporting System (C.A.R.S.)");
            while (running) {
                printMenu();
                try {
                    int choice = readInt(scanner, "Enter choice: ");
                    switch (choice) {
                        case 1 -> createIncident(scanner, service);
                        case 2 -> updateStatus(scanner, service);
                        case 3 -> listByDateRange(scanner, service);
                        case 4 -> searchByType(scanner, service);
                        case 5 -> generateReport(scanner, service);
                        case 6 -> findById(scanner, service);
                        case 0 -> running = false;
                        default -> System.out.println("Please enter a valid menu option.");
                    }
                } catch (IncidentNumberNotFoundException | IllegalArgumentException exception) {
                    System.out.println("Input error: " + exception.getMessage());
                } catch (DatabaseOperationException exception) {
                    System.out.println("Database error: " + exception.getMessage());
                }
            }
        } finally {
            DBConnection.closeConnection();
        }
        System.out.println("C.A.R.S. closed.");
    }

    private static void printMenu() {
        System.out.println("""

                1. Create incident
                2. Update incident status
                3. View incidents in date range
                4. Search incidents by type
                5. Generate incident report
                6. Find incident by ID
                0. Exit
                """);
    }

    private static void createIncident(Scanner scanner, ICrimeAnalysisService service) {
        IncidentType type = readEnum(scanner, "Incident type", IncidentType.class);
        LocalDate date = readDate(scanner, "Incident date (YYYY-MM-DD): ");
        double latitude = readDouble(scanner, "Latitude: ");
        double longitude = readDouble(scanner, "Longitude: ");
        System.out.print("Description: ");
        String description = scanner.nextLine().trim();
        IncidentStatus status = readEnum(scanner, "Status", IncidentStatus.class);

        Incident incident = new Incident(type, date, latitude, longitude, description, status);
        incident.setVictimId(readOptionalInt(scanner, "Victim ID (blank for none): "));
        incident.setSuspectId(readOptionalInt(scanner, "Suspect ID (blank for none): "));
        incident.setOfficerId(readOptionalInt(scanner, "Officer ID (blank for none): "));
        incident.setAgencyId(readOptionalInt(scanner, "Agency ID (blank for none): "));

        if (service.createIncident(incident)) {
            System.out.println("Incident created successfully with ID " + incident.getIncidentId());
        }
    }

    private static void updateStatus(Scanner scanner, ICrimeAnalysisService service)
            throws IncidentNumberNotFoundException {
        int incidentId = readInt(scanner, "Incident ID: ");
        IncidentStatus status = readEnum(scanner, "New status", IncidentStatus.class);
        service.updateIncidentStatus(status, incidentId);
        System.out.println("Incident status updated successfully.");
    }

    private static void listByDateRange(Scanner scanner, ICrimeAnalysisService service) {
        LocalDate startDate = readDate(scanner, "Start date (YYYY-MM-DD): ");
        LocalDate endDate = readDate(scanner, "End date (YYYY-MM-DD): ");
        printIncidents(service.getIncidentsInDateRange(startDate, endDate));
    }

    private static void searchByType(Scanner scanner, ICrimeAnalysisService service) {
        IncidentType type = readEnum(scanner, "Incident type", IncidentType.class);
        printIncidents(service.searchIncidents(type));
    }

    private static void generateReport(Scanner scanner, ICrimeAnalysisService service)
            throws IncidentNumberNotFoundException {
        int incidentId = readInt(scanner, "Incident ID: ");
        Incident incident = service.getIncidentById(incidentId)
                .orElseThrow(() -> new IncidentNumberNotFoundException(incidentId));
        Report report = service.generateIncidentReport(incident);
        System.out.println("Report generated successfully:");
        System.out.println(report);
    }

    private static void findById(Scanner scanner, ICrimeAnalysisService service)
            throws IncidentNumberNotFoundException {
        int incidentId = readInt(scanner, "Incident ID: ");
        Incident incident = service.getIncidentById(incidentId)
                .orElseThrow(() -> new IncidentNumberNotFoundException(incidentId));
        System.out.println(incident);
    }

    private static void printIncidents(Collection<Incident> incidents) {
        if (incidents.isEmpty()) {
            System.out.println("No incidents found.");
            return;
        }
        incidents.forEach(System.out::println);
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    private static Integer readOptionalInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                return null;
            }
            try {
                return Integer.valueOf(value);
            } catch (NumberFormatException exception) {
                System.out.println("Enter a whole number or leave the field blank.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException exception) {
                System.out.println("Enter a valid decimal number.");
            }
        }
    }

    private static LocalDate readDate(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException exception) {
                System.out.println("Use the format YYYY-MM-DD.");
            }
        }
    }

    private static <E extends Enum<E>> E readEnum(Scanner scanner, String label,
            Class<E> enumClass) {
        E[] values = enumClass.getEnumConstants();
        while (true) {
            System.out.println(label + " options:");
            for (int index = 0; index < values.length; index++) {
                System.out.printf("%d. %s%n", index + 1,
                        values[index].name().replace('_', ' '));
            }
            int selected = readInt(scanner, "Select option: ");
            if (selected >= 1 && selected <= values.length) {
                return values[selected - 1];
            }
            System.out.println("Select one of the listed options.");
        }
    }
}
