package com.wipro.cars.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.wipro.cars.exception.DatabaseOperationException;

public final class DBConnUtil {
    private DBConnUtil() {
    }

    public static Connection getConnection(String connectionString) {
        try {
            return DriverManager.getConnection(connectionString);
        } catch (SQLException exception) {
            throw new DatabaseOperationException("Unable to connect to database.", exception);
        }
    }
}
