package es.uco.pw.data.dao;

import java.sql.SQLException;
import java.util.List;

import es.uco.pw.data.entities.CourtEntity;

/**
 * Interface for data access operations related to court entities.
 */
public interface ICourtDAO {

    /**
     * Inserts a new court record into the database.
     *
     * @param court the {@link CourtEntity} to insert.
     * @return {@code true} if the court was successfully inserted, {@code false} otherwise.
     * @throws SQLException if a database access error occurs.
     */
    boolean insertCourt(CourtEntity court) throws SQLException;

    /**
     * Retrieves a court entity from the database by its name.
     *
     * @param courtName the name of the court to retrieve.
     * @return the {@link CourtEntity} corresponding to the specified name, or {@code null} if not found.
     * @throws SQLException if a database access error occurs.
     */
    CourtEntity selectCourtByName(String courtName) throws SQLException;

    /**
     * Retrieves all courts from the database.
     *
     * @return a {@link List} of {@link CourtEntity} objects representing all courts.
     * @throws SQLException if a database access error occurs.
     */
    List<CourtEntity> selectAllCourts() throws SQLException;

    /**
     * Updates the details of an existing court in the database.
     *
     * @param court the {@link CourtEntity} containing updated court details.
     * @return {@code true} if the court was successfully updated, {@code false} otherwise.
     * @throws SQLException if a database access error occurs.
     */
    boolean updateCourt(CourtEntity court) throws SQLException;

    /**
     * Deletes a court from the database by its name.
     *
     * @param courtName the name of the court to delete.
     * @return {@code true} if the court was successfully deleted, {@code false} otherwise.
     * @throws SQLException if a database access error occurs.
     */
    boolean deleteCourt(String courtName) throws SQLException;

    /**
     * Retrieves courts based on their type (indoor or outdoor).
     *
     * @param courtType {@code true} for indoor courts, {@code false} for outdoor courts.
     * @return a {@link List} of {@link CourtEntity} objects matching the specified type.
     * @throws SQLException if a database access error occurs.
     */
    List<CourtEntity> selectCourts(boolean courtType) throws SQLException;
}
