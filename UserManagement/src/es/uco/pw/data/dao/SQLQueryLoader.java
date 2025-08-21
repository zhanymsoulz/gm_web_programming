package es.uco.pw.data.dao;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class for loading SQL queries from a properties file.
 */
public class SQLQueryLoader {
    private static final Properties queries = new Properties();

    // Static block to load the queries during class initialization.
    static {
        try (InputStream input = SQLQueryLoader.class.getClassLoader().getResourceAsStream("sql.queries")) {
            if (input == null) {
                throw new IOException("Unable to find sql.queries file");
            }
            queries.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load SQL queries", e);
        }
    }

    /**
     * Retrieves the SQL query associated with the given key.
     *
     * @param key the key of the SQL query to retrieve.
     * @return the SQL query as a {@link String}.
     * @throws IllegalArgumentException if the key does not exist in the properties file.
     */
    public static String getQuery(String key) {
        String query = queries.getProperty(key);
        if (query == null) {
            throw new IllegalArgumentException("Query not found for key: " + key);
        }
        return query;
    }
}
