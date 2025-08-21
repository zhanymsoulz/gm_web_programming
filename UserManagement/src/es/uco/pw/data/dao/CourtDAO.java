package es.uco.pw.data.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import es.uco.pw.data.common.DatabaseConnection;
import es.uco.pw.data.entities.CourtEntity;

/**
 * DAO implementation for managing courts.
 * Provides methods for inserting, updating, deleting, and retrieving court entities from the database.
 */
public class CourtDAO implements ICourtDAO {

    /**
     * Inserts a new court into the database.
     *
     * @param court the CourtEntity object to insert
     * @return true if the court is successfully inserted, false otherwise
     * @throws SQLException if a database error occurs
     */
    @Override
    public boolean insertCourt(CourtEntity court) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("INSERT_COURT"))) {
            statement.setString(1, court.getCourtName());
            statement.setBoolean(2, court.getCourtType());
            statement.setBoolean(3, court.getCourtStatus());
            statement.setString(4, court.getCourtSize().name());
            statement.setInt(5, court.getMaxPlayers());
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Retrieves a court by its name from the database.
     *
     * @param courtName the name of the court to retrieve
     * @return a CourtEntity object if the court is found, null otherwise
     * @throws SQLException if a database error occurs
     */
    @Override
    public CourtEntity selectCourtByName(String courtName) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_COURT_BY_NAME"))) {
            statement.setString(1, courtName);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return new CourtEntity(
                            rs.getString("courtName"),
                            rs.getBoolean("courtStatus"),
                            rs.getBoolean("courtType"),
                            CourtEntity.CourtSize.valueOf(rs.getString("courtSize").toUpperCase()),
                            rs.getInt("maxPlayers")
                    );
                }
            }
        }
        return null;
    }

    /**
     * Retrieves all courts from the database.
     *
     * @return a list of CourtEntity objects representing all courts
     * @throws SQLException if a database error occurs
     */
    @Override
    public List<CourtEntity> selectAllCourts() throws SQLException {
        List<CourtEntity> courts = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_ALL_COURTS"));
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                courts.add(new CourtEntity(
                        rs.getString("courtName"),
                        rs.getBoolean("courtStatus"),
                        rs.getBoolean("courtType"),
                        CourtEntity.CourtSize.valueOf(rs.getString("courtSize").toUpperCase()),
                        rs.getInt("maxPlayers")
                ));
            }
        }
        return courts;
    }

    /**
     * Updates the status of a court in the database.
     *
     * @param court the CourtEntity object with updated details
     * @return true if the court is successfully updated, false otherwise
     * @throws SQLException if a database error occurs
     */
    @Override
    public boolean updateCourt(CourtEntity court) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("UPDATE_COURT"))) {
            statement.setBoolean(1, court.getCourtStatus());
            statement.setString(2, court.getCourtName());
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Deletes a court by its name from the database.
     *
     * @param courtName the name of the court to delete
     * @return true if the court is successfully deleted, false otherwise
     * @throws SQLException if a database error occurs
     */
    @Override
    public boolean deleteCourt(String courtName) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("DELETE_COURT"))) {
            statement.setString(1, courtName);
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Retrieves courts filtered by their type.
     *
     * @param courtType the type of courts to retrieve (e.g., indoor or outdoor)
     * @return a list of CourtEntity objects representing courts of the specified type
     * @throws SQLException if a database error occurs
     */
    @Override
    public List<CourtEntity> selectCourts(boolean courtType) throws SQLException {
        List<CourtEntity> courts = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_COURTS"))) {
            statement.setInt(1, 1); // Assuming this is an active flag
            statement.setInt(2, courtType ? 1 : 0);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    courts.add(new CourtEntity(
                            rs.getString("courtName"),
                            rs.getBoolean("courtStatus"),
                            rs.getBoolean("courtType"),
                            CourtEntity.CourtSize.valueOf(rs.getString("courtSize").toUpperCase()),
                            rs.getInt("maxPlayers")
                    ));
                }
            }
        }
        return courts;
    }
}
