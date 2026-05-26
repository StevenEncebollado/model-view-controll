package com.auth.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.auth.utils.LoggerUtil;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/auth_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "05092005sC";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            LoggerUtil.logError("Error al cargar driver PostgreSQL", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            LoggerUtil.logInfo("Conexión a BD exitosa");
            return connection;
        } catch (SQLException e) {
            LoggerUtil.logError("Error al conectar a la base de datos", e);
            throw e;
        }
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                LoggerUtil.logError("Error al cerrar conexión", e);
            }
        }
    }
}
