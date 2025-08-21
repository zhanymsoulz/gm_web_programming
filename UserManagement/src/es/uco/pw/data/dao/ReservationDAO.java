package es.uco.pw.data.dao;

import es.uco.pw.data.common.DatabaseConnection;
import es.uco.pw.data.entities.ReservationEntity;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO implementation for managing reservations.
 * Provides methods for inserting, updating, and retrieving reservations from the database.
 */
public class ReservationDAO implements IReservationDAO {

    /**
     * Inserts a new reservation into the database.
     *
     * @param reservation the reservation entity to insert
     * @return true if the reservation is successfully inserted, false otherwise
     */
    @Override
    public boolean insertReservation(ReservationEntity reservation) {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     SQLQueryLoader.getQuery("INSERT_RESERVATION"), Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, reservation.getUserId());
            preparedStatement.setString(2, reservation.getReservationType());
            preparedStatement.setInt(3, reservation.getNumberOfAdults());
            preparedStatement.setInt(4, reservation.getNumberOfChildren());
            preparedStatement.setString(5, reservation.getCourtName());
            preparedStatement.setInt(6, reservation.getDuration());
            preparedStatement.setFloat(7, reservation.getPrice());
            preparedStatement.setFloat(8, reservation.getDiscount());
            preparedStatement.setDate(9, Date.valueOf(reservation.getReservationDate()));
            preparedStatement.setInt(10, reservation.getPackageId());
            preparedStatement.setInt(11, reservation.getSessionNumber());

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Inserting reservation failed, no rows affected.");
            }

            try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    reservation.setReservationId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Inserting reservation failed, no ID obtained.");
                }
            }
            return true;
        } catch (SQLException e) {
            System.err.println("Error inserting reservation: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves a reservation by its ID.
     *
     * @param reservationId the ID of the reservation
     * @return the ReservationEntity object if found, null otherwise
     */
    @Override
    public ReservationEntity getReservationById(int reservationId) {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_RESERVATION_BY_ID"))) {
            preparedStatement.setInt(1, reservationId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new ReservationEntity(
                            resultSet.getInt("reservationId"),
                            resultSet.getString("userId"),
                            resultSet.getString("reservationType"),
                            resultSet.getInt("numberOfAdults"),
                            resultSet.getInt("numberOfChildren"),
                            resultSet.getString("courtName"),
                            resultSet.getInt("duration"),
                            resultSet.getFloat("price"),
                            resultSet.getFloat("discount"),
                            resultSet.getDate("reservationDate").toLocalDate(),
                            resultSet.getInt("voucherId"),
                            resultSet.getInt("session")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving reservation by ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieves all reservations from the database.
     *
     * @return a list of ReservationEntity objects representing all reservations
     */
    @Override
    public List<ReservationEntity> getAllReservations() {
        List<ReservationEntity> reservations = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_ALL_RESERVATIONS"));
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                reservations.add(new ReservationEntity(
                        resultSet.getInt("reservationId"),
                        resultSet.getString("userId"),
                        resultSet.getString("reservationType"),
                        resultSet.getInt("numberOfAdults"),
                        resultSet.getInt("numberOfChildren"),
                        resultSet.getString("courtName"),
                        resultSet.getInt("duration"),
                        resultSet.getFloat("price"),
                        resultSet.getFloat("discount"),
                        resultSet.getDate("reservationDate").toLocalDate(),
                        resultSet.getInt("voucherId"),
                        resultSet.getInt("session")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving all reservations: " + e.getMessage());
            e.printStackTrace();
        }
        return reservations;
    }

    /**
     * Updates an existing reservation in the database.
     *
     * @param reservation the reservation entity with updated details
     * @return true if the reservation is successfully updated, false otherwise
     * @throws SQLException if a database error occurs
     */
    @Override
    public boolean updateReservation(ReservationEntity reservation) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQLQueryLoader.getQuery("UPDATE_RESERVATION"))) {
            preparedStatement.setInt(1, reservation.getNumberOfAdults());
            preparedStatement.setInt(2, reservation.getNumberOfChildren());
            preparedStatement.setString(3, reservation.getCourtName());
            preparedStatement.setInt(4, reservation.getDuration());
            preparedStatement.setFloat(5, reservation.getPrice());
            preparedStatement.setFloat(6, reservation.getDiscount());
            preparedStatement.setDate(7, Date.valueOf(reservation.getReservationDate()));
            preparedStatement.setInt(8, reservation.getReservationId());
            return preparedStatement.executeUpdate() > 0;
        }
    }

    /**
     * Deletes a reservation by its ID.
     *
     * @param reservationId the ID of the reservation to delete
     * @return true if the reservation is successfully deleted, false otherwise
     * @throws SQLException if a database error occurs
     */
    @Override
    public boolean deleteReservation(int reservationId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("DELETE_RESERVATION"))) {
            statement.setInt(1, reservationId);
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Retrieves reservations for administrative purposes.
     *
     * @return a ResultSet containing reservations
     */
    @Override
    public ResultSet getReservationsForAdmin() {
        try {
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement stmt = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_RESERVATION_FOR_ADMIN"));
            return stmt.executeQuery();
        } catch (SQLException e) {
            System.err.println("Error retrieving reservations for admin: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieves the first reservation for a specific user.
     *
     * @param userEmail the email of the user
     * @return a ResultSet containing the first reservation for the user
     */
    @Override
    public ResultSet getFirstReservation(String userEmail) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement stmtFirst = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_FIRST_RESERVATION"));
            stmtFirst.setString(1, userEmail);
            return stmtFirst.executeQuery();
        } catch (SQLException e) {
            System.err.println("Error retrieving first reservation: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieves the next reservation for a specific user.
     *
     * @param userEmail the email of the user
     * @return a ResultSet containing the next reservation for the user
     */
    @Override
    public ResultSet getNextReservation(String userEmail) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement stmtNext = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_NEXT_RESERVATION"));
            stmtNext.setString(1, userEmail);
            stmtNext.setDate(2, Date.valueOf(LocalDate.now()));
            return stmtNext.executeQuery();
        } catch (SQLException e) {
            System.err.println("Error retrieving next reservation: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieves all reservations for a specific user.
     *
     * @param userEmail the email of the user
     * @return a ResultSet containing all reservations for the user
     */
    @Override
    public ResultSet getAllReservationsForUser(String userEmail) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement stmtNext = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_ALL_RESERVATIONS_FOR_USER"));
            stmtNext.setString(1, userEmail);
            return stmtNext.executeQuery();
        } catch (SQLException e) {
            System.err.println("Error retrieving all reservations for user: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    @Override
    public List<ReservationEntity> getReservationsByDateRange(Date startDate, Date endDate) throws SQLException {
        List<ReservationEntity> reservations = new ArrayList<>();
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_RESERVATIONS_BY_DATE_RANGE"))) {
             
            statement.setDate(1, startDate);
            statement.setDate(2, endDate);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                ReservationEntity reservation = new ReservationEntity();
                reservation.setReservationDate(rs.getDate("reservationDate").toLocalDate());
                reservation.setReservationType(rs.getString("reservationType"));
                reservation.setCourtName(rs.getString("courtName"));
                reservation.setDuration(rs.getInt("duration"));
                
                reservations.add(reservation);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving reservations by date range: " + e.getMessage());
            throw e;
        }

        return reservations;
    }

}

