package com.bussinesautomation.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;

public class Database {
    private static final Dotenv env = Dotenv.load();
    private static final String URL = env.get("DB_URL");

    public static  Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, env.get("DB_USER"), env.get("DB_PASSWORD"));
    }

}