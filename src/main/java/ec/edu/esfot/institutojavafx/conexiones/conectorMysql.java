package ec.edu.esfot.institutojavafx.conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectorMysql {
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/instituto";
    private static final String DEFAULT_USER = "root";

    public static Connection conectar() throws SQLException {
        String url = System.getenv().getOrDefault("DB_URL", DEFAULT_URL);
        String user = System.getenv().getOrDefault("DB_USER", DEFAULT_USER);
        String password = System.getenv().getOrDefault("DB_PASSWORD", "root");
        return DriverManager.getConnection(url, user, password);
    }

    public static Connection getConnection() throws SQLException {
        return new conectorMysql().conectar();
    }

    private static String envOrDefault(String key, String fallback) {
        String value = System.getenv(key);
        return (value == null || value.isBlank()) ? fallback : value;
    }
}
