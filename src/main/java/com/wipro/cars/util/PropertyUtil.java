package com.wipro.cars.util;

public final class PropertyUtil {
    private PropertyUtil() {
    }

    public static String getPropertyString(String propertyFileName) {
        return DBPropertyUtil.getConnectionString(propertyFileName);
    }
}
