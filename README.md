# Crime Analysis and Reporting System (C.A.R.S.)

Spring Boot REST API capstone project implementing the supplied crime-reporting case study
and the additional trainer requirements: camelCase, exception handling, validations,
Spring Data JPA, Spring Boot starters, Postman, Swagger/OpenAPI, and STS support.

## Technology

- Java 17
- Spring Boot 3.5.15
- Spring Web and embedded Tomcat
- Spring Data JPA / Hibernate
- Jakarta Bean Validation
- H2 embedded database
- springdoc OpenAPI / Swagger UI
- Maven
- JUnit 5 and MockMvc

## Run in STS

1. Extract the ZIP.
2. Open Spring Tool Suite.
3. Select `File -> Import -> Maven -> Existing Maven Projects`.
4. Select the extracted `CrimeAnalysisReportingSystem` folder.
5. Click `Finish` and wait for Maven dependencies to download.
6. Open `src/main/java/com/wipro/cars/CrimeAnalysisReportingApplication.java`.
7. Right-click and choose `Run As -> Spring Boot App`.
8. Wait for the console message showing Tomcat started on port `8080`.

The application runs at `http://localhost:8080`.

## Swagger

Open:

```text
http://localhost:8080/swagger-ui.html
```

OpenAPI JSON:

```text
http://localhost:8080/v3/api-docs
```

## Postman

Import:

```text
postman/CrimeAnalysisReportingSystem.postman_collection.json
```

Run `Create Incident` first. Its test script automatically stores the returned incident ID
for the remaining requests.

## Main APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/incidents` | Create an incident |
| GET | `/api/incidents/{incidentId}` | Find an incident |
| GET | `/api/incidents` | Search all or filter by dates/type |
| PATCH | `/api/incidents/{incidentId}/status` | Update status |
| POST | `/api/incidents/{incidentId}/evidence` | Add evidence |
| GET | `/api/incidents/{incidentId}/evidence` | List evidence |
| POST | `/api/incidents/{incidentId}/reports` | Generate report |
| GET | `/api/incidents/{incidentId}/reports` | List reports |

Search examples:

```text
GET /api/incidents?incidentType=THEFT
GET /api/incidents?startDate=2026-01-01&endDate=2026-12-31
GET /api/incidents?startDate=2026-01-01&endDate=2026-12-31&incidentType=THEFT
```

Enum values:

- Incident types: `ROBBERY`, `HOMICIDE`, `THEFT`, `ASSAULT`, `FRAUD`,
  `CYBERCRIME`, `VANDALISM`, `OTHER`
- Incident statuses: `OPEN`, `CLOSED`, `UNDER_INVESTIGATION`

## Validation and exceptions

- Required fields use Jakarta validation annotations.
- Incident dates cannot be in the future.
- Latitude and longitude ranges are validated.
- Blank and oversized descriptions are rejected.
- Invalid IDs throw `IncidentNumberNotFoundException`.
- `GlobalExceptionHandler` returns consistent JSON errors.
- Closed incidents cannot be reopened.

## Database

No external database server is required. H2 data is stored in `data/carsdb`.

H2 console:

```text
http://localhost:8080/h2-console
```

Use:

```text
JDBC URL: jdbc:h2:file:./data/carsdb;AUTO_SERVER=TRUE;DB_CLOSE_ON_EXIT=FALSE
User: sa
Password: leave blank
```

Sample agency, officer, victim, suspect, and incident records are inserted on the first run.

## Tests

In STS, right-click the project and select `Run As -> Maven test`, or run:

```text
mvn clean test
```

The integration tests cover incident creation, request validation, missing incident handling,
searching, and status updates.
