# Crime Analysis and Reporting System (C.A.R.S.)

This is a complete Java/JDBC capstone project based on the supplied Wipro case study.
It uses an embedded H2 SQL database by default, so no database installation is required.

## Requirements

- Eclipse IDE for Java Developers (with Maven/m2e)
- JDK 17 or newer
- Internet access the first time Maven downloads dependencies

## Import into Eclipse

1. Extract the ZIP file.
2. Open Eclipse.
3. Select `File -> Import -> Maven -> Existing Maven Projects`.
4. Browse to the extracted `CrimeAnalysisReportingSystem` folder.
5. Select the detected `pom.xml` and click `Finish`.
6. Wait for Maven dependency download and project build to finish.
7. Open `src/main/java/com/wipro/cars/main/MainModule.java`.
8. Right-click the file and select `Run As -> Java Application`.

The database is created automatically in the project's `data` directory. Sample agency,
officer, victim, suspect, and incident records are also inserted automatically.
The sample records use ID `1000`, which can be entered in the optional ID prompts.

## Run tests

In Eclipse, right-click the project and select `Run As -> Maven test`, or run:

```text
mvn test
```

## Command-line run

```text
mvn clean test
mvn exec:java
```

## Database configuration

Default settings are in `src/main/resources/db.properties`.

```properties
db.driver=org.h2.Driver
db.url=jdbc:h2:file:./data/carsdb;AUTO_SERVER=TRUE;DB_CLOSE_ON_EXIT=FALSE
db.username=sa
db.password=
```

The utility classes support environment variables too:

- `CARS_DB_DRIVER`
- `CARS_DB_URL`
- `CARS_DB_USERNAME`
- `CARS_DB_PASSWORD`

To use MySQL, add the MySQL JDBC dependency to `pom.xml`, change the four properties,
and adapt `schema.sql` if required.

## Project packages

- `entity`: Plain entity/model classes and enums
- `dao`: Service interface and JDBC implementation
- `com.wipro.myexceptions`: Required user-defined incident exception
- `exception`: Database operation exception
- `util`: Property, connection, and database initialization utilities
- `main`: Menu-driven console application
- `src/test/java`: JUnit test cases
- `database`: Standalone copies of the schema and sample data scripts

## Demonstrated functionality

- Create an incident
- Update incident status
- Find incidents in a date range
- Search incidents by type
- Generate and save an incident report
- Find an incident by ID
- Handle an invalid incident number with a custom exception
- Persist data through JDBC
- Validate functionality with JUnit tests
