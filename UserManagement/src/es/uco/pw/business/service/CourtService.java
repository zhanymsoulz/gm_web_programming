package es.uco.pw.business.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import es.uco.pw.business.dto.CourtDTO;
import es.uco.pw.data.dao.CourtDAO;
import es.uco.pw.data.entities.CourtEntity;

/**
 * Service class for managing courts.
 * Provides methods for registering, updating, and retrieving courts.
 */
public class CourtService {

    private final CourtDAO courtDAO;

    /**
     * Constructor to initialize CourtDAO.
     */
    public CourtService() {
        this.courtDAO = new CourtDAO();
    }

    /**
     * Registers a new court in the system.
     *
     * @param courtDTO the court details to register
     * @return true if the court is successfully registered, false otherwise
     */
    public boolean registerCourt(CourtDTO courtDTO) {
        try {
            if (getCourtByName(courtDTO.getCourtName()) != null) {
                System.out.println("Court already exists.");
                return false;
            }
        } catch (SQLException e) {
            System.err.println("Error checking court existence: " + e.getMessage());
            return false;
        }

        CourtEntity court = new CourtEntity(
                courtDTO.getCourtName(),
                courtDTO.getCourtStatus(),
                courtDTO.getCourtType(),
                CourtEntity.CourtSize.valueOf(courtDTO.getCourtSize().toUpperCase()),
                courtDTO.getMaxPlayers()
        );

        try {
            courtDAO.insertCourt(court);
            return true;
        } catch (SQLException e) {
            System.err.println("Error registering court: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Updates the status of an existing court.
     *
     * @param courtName   the name of the court to update
     * @param courtStatus the new status of the court
     * @return true if the update is successful, false otherwise
     * @throws SQLException if an error occurs while updating the court
     */
    public boolean updateCourt(String courtName, boolean courtStatus) throws SQLException {
        CourtEntity court = getCourtByName(courtName);
        if (court == null) {
            System.out.println("Court not found.");
            return false;
        }
        court.setCourtStatus(courtStatus);
        return courtDAO.updateCourt(court);
    }

    /**
     * Retrieves a list of all courts in the system.
     *
     * @return a list of CourtDTO objects representing all courts
     */
    public List<CourtDTO> listAllCourts() {
        List<CourtDTO> courtDTOs = new ArrayList<>();
        try {
            List<CourtEntity> courts = courtDAO.selectAllCourts();
            for (CourtEntity court : courts) {
                courtDTOs.add(new CourtDTO(
                        court.getCourtName(),
                        court.getCourtStatus(),
                        court.getCourtType(),
                        court.getCourtSize().name(),
                        court.getMaxPlayers()
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error listing courts: " + e.getMessage());
        }
        return courtDTOs;
    }

    /**
     * Retrieves a list of courts filtered by court type.
     *
     * @param courtType the type of courts to retrieve (e.g., indoor or outdoor)
     * @return a list of CourtDTO objects matching the specified court type
     */
    public List<CourtDTO> listCourts(boolean courtType) {
        List<CourtDTO> courtDTOs = new ArrayList<>();
        try {
            List<CourtEntity> courts = courtDAO.selectCourts(courtType);
            for (CourtEntity court : courts) {
                courtDTOs.add(new CourtDTO(
                        court.getCourtName(),
                        court.getCourtStatus(),
                        court.getCourtType(),
                        court.getCourtSize().name(),
                        court.getMaxPlayers()
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error listing courts: " + e.getMessage());
        }
        return courtDTOs;
    }

    /**
     * Retrieves a court by its name.
     *
     * @param courtName the name of the court to retrieve
     * @return a CourtEntity object representing the court, or null if not found
     * @throws SQLException if an error occurs while retrieving the court
     */
    public CourtEntity getCourtByName(String courtName) throws SQLException {
        return courtDAO.selectCourtByName(courtName);
    }
}
