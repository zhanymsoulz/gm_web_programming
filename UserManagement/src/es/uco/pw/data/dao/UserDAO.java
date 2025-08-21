package es.uco.pw.data.dao;

import es.uco.pw.data.common.DatabaseConnection;
import es.uco.pw.data.entities.UserEntity;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO implementation for managing users.
 * Provides methods for inserting, updating, deleting, and retrieving users from the database.
 */
public class UserDAO implements IUserDAO {

    /**
     * Inserts a new user into the database.
     *
     * @param user the user entity to insert
     * @throws SQLException if a database error occurs
     */
    @Override
    public void insertUser(UserEntity user) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQLQueryLoader.getQuery("INSERT_USERS_SQL"))) {
            preparedStatement.setString(1, user.getEmail());
            preparedStatement.setString(2, user.getFullName());
            preparedStatement.setDate(3, Date.valueOf(user.getDateOfBirth()));
            preparedStatement.setDate(4, Date.valueOf(user.getRegistrationDate()));
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error inserting user in DAO layer: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    /**
     * Inserts a new client into the clients table.
     *
     * @param user the user entity to insert
     * @throws SQLException if a database error occurs
     */
    @Override
    public void insertClient(UserEntity user) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQLQueryLoader.getQuery("INSERT_CLIENTS_SQL"))) {
            preparedStatement.setString(1, user.getEmail());
            preparedStatement.setString(2, user.getPassword());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error inserting client in DAO layer: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Retrieves a user by their email.
     *
     * @param email the email of the user to retrieve
     * @return a UserEntity object if the user is found, null otherwise
     */
    @Override
    public UserEntity selectUser(String email) {
        UserEntity user = null;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_USER_BY_EMAIL"))) {
            preparedStatement.setString(1, email);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString("name");
                    LocalDate dateOfBirth = rs.getDate("birthDate").toLocalDate();
                    LocalDate registrationDate = rs.getDate("registrationDate").toLocalDate();
                    user = new UserEntity(email, name, dateOfBirth, registrationDate);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error selecting user by email in DAO layer: " + e.getMessage());
            e.printStackTrace();
        }
        return user;
    }

    /**
     * Retrieves all users from the database.
     *
     * @return a list of UserEntity objects representing all users
     */
    @Override
    public List<UserEntity> selectAllUsers() {
        List<UserEntity> users = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_ALL_USERS"));
             ResultSet rs = preparedStatement.executeQuery()) {
            while (rs.next()) {
                String email = rs.getString("email");
                String name = rs.getString("name");
                LocalDate dateOfBirth = rs.getDate("birthDate").toLocalDate();
                LocalDate registrationDate = rs.getDate("registrationDate").toLocalDate();
                users.add(new UserEntity(email, name, dateOfBirth, registrationDate));
            }
        } catch (SQLException e) {
            System.err.println("Error selecting all users in DAO layer: " + e.getMessage());
            e.printStackTrace();
        }
        return users;
    }

    /**
     * Deletes a user by their email.
     *
     * @param email the email of the user to delete
     * @return true if the user is successfully deleted, false otherwise
     * @throws SQLException if a database error occurs
     */
    @Override
    public boolean deleteUser(String email) throws SQLException {
        boolean rowDeleted;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("DELETE_USERS_SQL"))) {
            statement.setString(1, email);
            rowDeleted = statement.executeUpdate() > 0;
        }
        return rowDeleted;
    }

    /**
     * Updates an existing user's details.
     *
     * @param user the user entity with updated details
     * @return true if the user is successfully updated, false otherwise
     * @throws SQLException if a database error occurs
     */
    @Override
    public boolean updateUser(UserEntity user) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("UPDATE_USERS_SQL"))) {
            statement.setString(1, user.getFullName());
            statement.setDate(2, Date.valueOf(user.getDateOfBirth()));
            statement.setDate(3, Date.valueOf(user.getRegistrationDate()));
            statement.setString(4, user.getEmail());
            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }

    /**
     * Retrieves a client by their email and password.
     *
     * @param email    the email of the client
     * @param password the password of the client
     * @return a UserEntity object if the credentials match, null otherwise
     */
    @Override
    public UserEntity getClientByCredentials(String email, String password) {
        UserEntity user = null;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQLQueryLoader.getQuery("SELECT_CLIENTS"))) {
            stmt.setString(1, email);
            stmt.setString(2, password);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    user = new UserEntity(null, null);
                    user.setEmail(rs.getString("email"));
                    user.setPassword(rs.getString("password"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving client by credentials in DAO layer: " + e.getMessage());
            e.printStackTrace();
        }
        return user;
    }
}