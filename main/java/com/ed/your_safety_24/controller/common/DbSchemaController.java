package com.ed.your_safety_24.controller.common;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * Controller for database schema inspection (development only)
 * Should be disabled in production
 */
@RestController
@RequestMapping("/api/db")
public class DbSchemaController {

    private final JdbcTemplate jdbcTemplate;

    public DbSchemaController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Get database schema information
     * WARNING: Only for development use!
     */
    @GetMapping("/schema")
    public List<Map<String, Object>> getSchema() {
        return jdbcTemplate.queryForList(
                "SELECT table_name, column_name, data_type, is_nullable " +
                        "FROM information_schema.columns " +
                        "WHERE table_schema = 'public' " +
                        "ORDER BY table_name, ordinal_position");
    }

    /**
     * Get users table sample (for debugging)
     * WARNING: Only for development use!
     */
    @GetMapping("/users-table")
    public List<Map<String, Object>> getUsersTable() {
        return jdbcTemplate.queryForList("SELECT * FROM users LIMIT 1");
    }
}

