package com.wipro.cars.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import com.wipro.cars.exception.DatabaseOperationException;

public final class DBPropertyUtil {
    private DBPropertyUtil() {
    }

    public static String getConnectionString(String propertyFileName) {
        return getProperties(propertyFileName).getProperty("db.url");
    }

    public static Properties getProperties(String propertyFileName) {
        Properties properties = new Properties();
        try (InputStream input = DBPropertyUtil.class.getClassLoader()
                .getResourceAsStream(propertyFileName)) {
            if (input == null) {
                throw new DatabaseOperationException(
                        "Database property file not found: " + propertyFileName);
            }
            properties.load(input);
            applyOverride(properties, "db.driver", "cars.db.driver", "CARS_DB_DRIVER");
            applyOverride(properties, "db.url", "cars.db.url", "CARS_DB_URL");
            applyOverride(properties, "db.username", "cars.db.username", "CARS_DB_USERNAME");
            applyOverride(properties, "db.password", "cars.db.password", "CARS_DB_PASSWORD");
            return properties;
        } catch (IOException exception) {
            throw new DatabaseOperationException("Unable to read database properties.", exception);
        }
    }

    private static void applyOverride(Properties properties, String propertyKey,
            String systemPropertyKey, String environmentKey) {
        String value = System.getProperty(systemPropertyKey);
        if (value == null || value.isBlank()) {
            value = System.getenv(environmentKey);
        }
        if (value != null && !value.isBlank()) {
            properties.setProperty(propertyKey, value);
        }
    }
}
