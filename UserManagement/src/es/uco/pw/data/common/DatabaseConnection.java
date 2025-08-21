package es.uco.pw.data.common;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static String jdbcUrl;
    private static String jdbcUsername;
    private static String jdbcPassword;

    // Static block to load properties from config.properties
    static {
        try (InputStream input = DatabaseConnection.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IOException("Unable to find config.properties");
            }

            // Load properties from the file
            Properties props = new Properties();
            props.load(input);

            // Assign values to variables
            jdbcUrl = props.getProperty("jdbc.url");
            jdbcUsername = props.getProperty("jdbc.username");
            jdbcPassword = props.getProperty("jdbc.password");

            if (jdbcUrl == null || jdbcUsername == null || jdbcPassword == null) {
                throw new IllegalArgumentException("Missing required database properties");
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load database configuration", e);
        }
    }

    // Private constructor to prevent instantiation
    private DatabaseConnection() {}

    // Static method to get a database connection
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.jdbc.Driver"); // Updated driver class name
            return DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found", e);
        }
    }
}
