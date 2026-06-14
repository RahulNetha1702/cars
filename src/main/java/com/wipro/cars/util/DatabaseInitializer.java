package com.wipro.cars.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.wipro.cars.exception.DatabaseOperationException;

public final class DatabaseInitializer {
    private DatabaseInitializer() {
    }

    public static void initialize(Connection connection) {
        executeScript(connection, "schema.sql");
        executeScript(connection, "data.sql");
    }

    private static void executeScript(Connection connection, String resourceName) {
        String script = readResource(resourceName);
        for (String sql : script.split(";")) {
            String statementText = stripLineComments(sql).trim();
            if (statementText.isEmpty()) {
                continue;
            }
            try (Statement statement = connection.createStatement()) {
                statement.execute(statementText);
            } catch (SQLException exception) {
                throw new DatabaseOperationException(
                        "Unable to execute database script " + resourceName
                                + ". Failed statement: " + statementText,
                        exception);
            }
        }
    }

    private static String stripLineComments(String text) {
        StringBuilder result = new StringBuilder();
        for (String line : text.split("\\R")) {
            if (!line.trim().startsWith("--")) {
                result.append(line).append(System.lineSeparator());
            }
        }
        return result.toString();
    }

    private static String readResource(String resourceName) {
        try (InputStream input = DatabaseInitializer.class.getClassLoader()
                .getResourceAsStream(resourceName)) {
            if (input == null) {
                throw new DatabaseOperationException("SQL resource not found: " + resourceName);
            }
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new DatabaseOperationException("Unable to read SQL resource: " + resourceName,
                    exception);
        }
    }
}
