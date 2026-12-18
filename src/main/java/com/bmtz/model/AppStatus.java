package com.bmtz.model;

/**
 * Represents application and database connectivity status for the home view.
 */
public record AppStatus(
        String appName,
        String status,
        boolean databaseConnected,
        String databaseVersion
) {
}
