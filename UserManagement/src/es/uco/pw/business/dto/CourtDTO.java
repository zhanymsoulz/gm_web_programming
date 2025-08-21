package es.uco.pw.business.dto;

/**
 * Data Transfer Object (DTO) for Court.
 * 
 * This class encapsulates the data for a court, including its name, status,
 * type, size, and maximum number of players. It provides getter and setter
 * methods for accessing and modifying these fields.
 */
public class CourtDTO {

    /** The name of the court. */
    private String courtName;

    /** The availability status of the court (true if available, false otherwise). */
    private boolean courtStatus;

    /** The type of the court (true for indoor, false for outdoor). */
    private boolean courtType;

    /** The size of the court (e.g., MINIBASKET, ADULTS, etc.). */
    private String courtSize;

    /** The maximum number of players allowed on the court. */
    private int maxPlayers;

    /**
     * Constructs a CourtDTO object with the specified properties.
     * 
     * @param courtName   the name of the court
     * @param courtStatus the availability status of the court
     * @param courtType   the type of the court (true for indoor, false for outdoor)
     * @param courtSize   the size of the court
     * @param maxPlayers  the maximum number of players allowed on the court
     */
    public CourtDTO(String courtName, boolean courtStatus, boolean courtType, String courtSize, int maxPlayers) {
        this.courtName = courtName;
        this.courtStatus = courtStatus;
        this.courtType = courtType;
        this.courtSize = courtSize;
        this.maxPlayers = maxPlayers;
    }

    /**
     * Gets the name of the court.
     * 
     * @return the name of the court
     */
    public String getCourtName() {
        return courtName;
    }

    /**
     * Sets the name of the court.
     * 
     * @param courtName the new name of the court
     */
    public void setCourtName(String courtName) {
        this.courtName = courtName;
    }

    /**
     * Gets the availability status of the court.
     * 
     * @return true if the court is available, false otherwise
     */
    public boolean getCourtStatus() {
        return courtStatus;
    }

    /**
     * Sets the availability status of the court.
     * 
     * @param courtStatus true to mark the court as available, false otherwise
     */
    public void setCourtStatus(boolean courtStatus) {
        this.courtStatus = courtStatus;
    }

    /**
     * Gets the type of the court.
     * 
     * @return true if the court is indoor, false if it is outdoor
     */
    public boolean getCourtType() {
        return courtType;
    }

    /**
     * Sets the type of the court.
     * 
     * @param courtType true for indoor, false for outdoor
     */
    public void setIndoor(boolean courtType) {
        this.courtType = courtType;
    }

    /**
     * Gets the size of the court.
     * 
     * @return the size of the court
     */
    public String getCourtSize() {
        return courtSize;
    }

    /**
     * Sets the size of the court.
     * 
     * @param courtSize the new size of the court
     */
    public void setCourtSize(String courtSize) {
        this.courtSize = courtSize;
    }

    /**
     * Gets the maximum number of players allowed on the court.
     * 
     * @return the maximum number of players
     */
    public int getMaxPlayers() {
        return maxPlayers;
    }

    /**
     * Sets the maximum number of players allowed on the court.
     * 
     * @param maxPlayers the new maximum number of players
     */
    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    /**
     * Returns a string representation of the CourtDTO object.
     * 
     * @return a string containing the court's details
     */
    @Override
    public String toString() {
        return "CourtDTO [courtName=" + courtName + ", courtStatus=" + courtStatus + ", courtType=" + courtType
                + ", courtSize=" + courtSize + ", maxPlayers=" + maxPlayers + "]";
    }
}
