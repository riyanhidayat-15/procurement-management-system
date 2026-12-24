package com.bussinesautomation.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.SQLException;

import org.junit.jupiter.api.Test;

public class DatabaseTest {
    @Test
    void testConnection() throws SQLException {
        try (Connection conn = Database.connect()) {
            assertTrue(conn.isValid(5));
            assertEquals("business_automation_db", conn.getCatalog());
        }
    }
}
