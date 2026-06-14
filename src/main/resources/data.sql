MERGE INTO law_enforcement_agencies (agency_id, agency_name, jurisdiction, contact_information)
KEY (agency_id) VALUES (1000, 'Central City Police Department', 'Central City', 'controlroom@ccpd.example, +1-555-0100');

MERGE INTO officers (officer_id, first_name, last_name, badge_number, rank_name, contact_information, agency_id)
KEY (officer_id) VALUES (1000, 'Aarav', 'Sharma', 'CCPD-1001', 'Inspector', 'aarav.sharma@ccpd.example', 1000);

MERGE INTO victims (victim_id, first_name, last_name, date_of_birth, gender, contact_information)
KEY (victim_id) VALUES (1000, 'Meera', 'Iyer', DATE '1994-06-18', 'Female', '+1-555-0111');

MERGE INTO suspects (suspect_id, first_name, last_name, date_of_birth, gender, contact_information)
KEY (suspect_id) VALUES (1000, 'Unknown', 'Suspect', NULL, 'Unknown', 'Not available');

MERGE INTO incidents (incident_id, incident_type, incident_date, latitude, longitude, description,
status, victim_id, suspect_id, officer_id, agency_id)
KEY (incident_id) VALUES (1000, 'THEFT', DATE '2026-01-15', 12.9715987, 77.5945627,
'Mobile phone reported stolen near the central bus station.', 'UNDER_INVESTIGATION', 1000, 1000, 1000, 1000);

MERGE INTO incident_victims (incident_id, victim_id) KEY (incident_id, victim_id) VALUES (1000, 1000);
MERGE INTO incident_suspects (incident_id, suspect_id) KEY (incident_id, suspect_id) VALUES (1000, 1000);
