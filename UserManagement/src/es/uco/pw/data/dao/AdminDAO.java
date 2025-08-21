package es.uco.pw.data.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import es.uco.pw.data.common.DatabaseConnection;
import es.uco.pw.data.entities.AdminEntity;

/**
 * DAO class for managing admin-related operations.
 * Provides methods to retrieve admin credentials from the database.
 */
public class AdminDAO implements IAdminDAO{

    /**
     * Retrieves an admin by their username and password.
     *
     * @param username the admin's username
     * @param password the admin's password
     * @return an AdminEntity object if credentials are valid, null otherwise
     */
	@Override
    public AdminEntity getAdminByCredentials(String username, String password) {
        AdminEntity admin = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQLQueryLoader.getQuery("SELECT_ADMIN"))) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    admin = new AdminEntity();
                    admin.setUsername(rs.getString("username"));
                    admin.setPassword(rs.getString("password"));
                }
            }
        } catch (Exception e) {
            System.err.println("Error retrieving admin credentials: " + e.getMessage());
            e.printStackTrace();
        }

        return admin;
    }
}