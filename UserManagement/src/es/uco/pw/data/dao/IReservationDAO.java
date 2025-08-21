package es.uco.pw.data.dao;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import es.uco.pw.data.entities.ReservationEntity;

/**
 * Interface for data access operations related to reservation entities.
 */
public interface IReservationDAO {

    /**
     * Inserts a new reservation into the database.
     *
     * @param reservation the {@link ReservationEntity} to insert.
     * @return {@code true} if the reservation was successfully inserted, {@code false} otherwise.
     */
    boolean insertReservation(ReservationEntity reservation);

    /**
     * Updates the details of an existing reservation in the database.
     *
     * @param reservation the {@link ReservationEntity} containing updated reservation details.
     * @return {@code true} if the reservation was successfully updated, {@code false} otherwise.
     * @throws SQLException if a database access error occurs.
     */
    boolean updateReservation(ReservationEntity reservation) throws SQLException;

    /**
     * Deletes a reservation from the database by its ID.
     *
     * @param reservationId the ID of the reservation to delete.
     * @return {@code true} if the reservation was successfully deleted, {@code false} otherwise.
     * @throws SQLException if a database access error occurs.
     */
    boolean deleteReservation(int reservationId) throws SQLException;

    /**
     * Retrieves a reservation by its ID.
     *
     * @param reservationId the ID of the reservation to retrieve.
     * @return the {@link ReservationEntity} corresponding to the specified ID, or {@code null} if not found.
     */
    ReservationEntity getReservationById(int reservationId);

    /**
     * Retrieves all reservations from the database.
     *
     * @return a {@link List} of {@link ReservationEntity} objects representing all reservations.
     */
    List<ReservationEntity> getAllReservations();

    /**
     * Retrieves all reservations for a specific user.
     *
     * @param userEmail the email of the user whose reservations are to be retrieved.
     * @return a {@link ResultSet} containing the reservations for the specified user.
     */
    ResultSet getAllReservationsForUser(String userEmail);

    /**
     * Retrieves the next upcoming reservation for a specific user.
     *
     * @param userEmail the email of the user whose next reservation is to be retrieved.
     * @return a {@link ResultSet} containing the next reservation for the specified user.
     */
    ResultSet getNextReservation(String userEmail);

    /**
     * Retrieves all reservations data for administrative purposes.
     *
     * @return a {@link ResultSet} containing reservations data for admin view.
     */
    ResultSet getReservationsForAdmin();

    /**
     * Retrieves the first reservation for a specific user.
     *
     * @param userEmail the email of the user whose first reservation is to be retrieved.
     * @return a {@link ResultSet} containing the first reservation for the specified user.
     */
    ResultSet getFirstReservation(String userEmail);

    /**
     * Retrieves reservations within a specific date range.
     *
     * @param startDate the start date of the range.
     * @param endDate   the end date of the range.
     * @return a {@link List} of {@link ReservationEntity} objects representing the reservations within the specified range.
     * @throws SQLException if a database access error occurs.
     */
    List<ReservationEntity> getReservationsByDateRange(Date startDate, Date endDate) throws SQLException;
}
