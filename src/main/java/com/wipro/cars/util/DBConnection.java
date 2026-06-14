package com.wipro.cars.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import com.wipro.cars.exception.DatabaseOperationException;

public final class DBConnection {
    private static Connection connection;

    private DBConnection() {
    }

    public static synchronized Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Properties properties = DBPropertyUtil.getProperties("db.properties");
                Class.forName(properties.getProperty("db.driver"));
                connection = DriverManager.getConnection(
                        properties.getProperty("db.url"),
                        properties.getProperty("db.username"),
                        properties.getProperty("db.password"));
                DatabaseInitializer.initialize(connection);
            }
            return connection;
        } catch (SQLException | ClassNotFoundException exception) {
            throw new DatabaseOperationException("Database connection could not be created.",
                    exception);
        }
    }

    public static synchronized void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException exception) {
                throw new DatabaseOperationException("Database connection could not be closed.",
                        exception);
            } finally {
                connection = null;
            }
        }
    }
}
