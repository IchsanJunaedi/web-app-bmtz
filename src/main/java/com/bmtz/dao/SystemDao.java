package com.bmtz.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * Data Access Object for system-level PostgreSQL queries.
 */
@Repository
public class SystemDao {

    private final JdbcTemplate jdbcTemplate;

    public SystemDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Queries PostgreSQL server version to verify database connectivity.
     *
     * @return PostgreSQL version string
     */
    public String fetchDatabaseVersion() {
        return jdbcTemplate.queryForObject("SELECT version()", String.class);
    }
}
