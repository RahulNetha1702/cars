package com.wipro.myexceptions;

public class IncidentNumberNotFoundException extends Exception {
    private static final long serialVersionUID = 1L;

    public IncidentNumberNotFoundException(int incidentId) {
        super("Incident number " + incidentId + " does not exist in the database.");
    }

    public IncidentNumberNotFoundException(String message) {
        super(message);
    }
}
