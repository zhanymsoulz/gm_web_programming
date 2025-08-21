package es.uco.pw.data.dao;

import java.sql.SQLException;
import java.util.List;

import es.uco.pw.data.entities.UserEntity;

/**
 * Interface for data access operations related to user entities.
 */
public interface IUserDAO {

    /**
     * Inserts a new user into the database.
     *
     * @param user the {@link UserEntity} to insert.
     * @throws SQLException if a database access error occurs.
     */
    void insertUser(UserEntity user) throws SQLException;

    /**
     * Retrieves a user by their email.
     *
     * @param email the email of the user to retrieve.
     * @return the {@link UserEntity} corresponding to the specified email, or {@code null} if not found.
     */
    UserEntity selectUser(String email);

    /**
     * Retrieves all users from the database.
     *
     * @return a {@link List} of {@link UserEntity} objects representing all users.
     */
    List<UserEntity> selectAllUsers();

    /**
     * Deletes a user from the database by their email.
     *
     * @param email the email of the user to delete.
     * @return {@code true} if the user was successfully deleted, {@code false} otherwise.
     * @throws SQLException if a database access error occurs.
     */
    boolean deleteUser(String email) throws SQLException;

    /**
     * Updates the details of an existing user in the database.
     *
     * @param user the {@link UserEntity} containing updated user details.
     * @return {@code true} if the user was successfully updated, {@code false} otherwise.
     * @throws SQLException if a database access error occurs.
     */
    boolean updateUser(UserEntity user) throws SQLException;

    /**
     * Retrieves a client by their email and password for authentication purposes.
     *
     * @param email    the email of the client to retrieve.
     * @param password the password of the client to retrieve.
     * @return the {@link UserEntity} corresponding to the specified email and password, or {@code null} if not found.
     */
    UserEntity getClientByCredentials(String email, String password);

    /**
     * Inserts a new client into the database.
     *
     * @param user the {@link UserEntity} to insert as a client.
     * @throws SQLException if a database access error occurs.
     */
    void insertClient(UserEntity user) throws SQLException;
}
