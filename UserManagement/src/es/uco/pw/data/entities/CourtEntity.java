package es.uco.pw.data.entities;

/**
 * Represents a Court entity with attributes such as name, status, type, size, and maximum players allowed.
 */
public class CourtEntity {

    /**
     * Enum representing the size of the court.
     * Options:
     * - MINIBASKET
     * - ADULTS
     * - THREE_VS_THREE
     */
    public enum CourtSize {
        MINIBASKET, ADULTS, THREE_VS_THREE
    }

    /** The name of the court. */
    private String courtName;

    /** The status of the court. True if available, false otherwise. */
    private boolean courtStatus;

    /** The type of the court. True for indoor, false for outdoor. */
    private boolean courtType;

    /** The size of the court. */
    private CourtSize courtSize;

    /** The maximum number of players allowed on the court. */
    private int maxPlayers;

    /**
     * Constructs a new CourtEntity with the specified attributes.
     *
     * @param courtName  the name of the court.
     * @param courtStatus the availability status of the court (true for available).
     * @param courtType the type of the court (true for indoor, false for outdoor).
     * @param courtSize the size of the court.
     * @param maxPlayers the maximum number of players allowed on the court.
     */
    public CourtEntity(String courtName, boolean courtStatus, boolean courtType, CourtSize courtSize, int maxPlayers) {
        this.courtName = courtName;
        this.courtStatus = courtStatus;
        this.courtType = courtType;
        this.courtSize = courtSize;
        this.maxPlayers = maxPlayers;
    }

    /**
     * Gets the name of the court.
     *
     * @return the name of the court.
     */
    public String getCourtName() {
        return courtName;
    }

    /**
     * Sets the name of the court.
     *
     * @param courtName the name of the court to set.
     */
    public void setCourtName(String courtName) {
        this.courtName = courtName;
    }

    /**
     * Gets the status of the court.
     *
     * @return true if the court is available, false otherwise.
     */
    public boolean getCourtStatus() {
        return courtStatus;
    }

    /**
     * Sets the status of the court.
     *
     * @param courtStatus true if the court is available, false otherwise.
     */
    public void setCourtStatus(boolean courtStatus) {
        this.courtStatus = courtStatus;
    }

    /**
     * Gets the type of the court.
     *
     * @return true if the court is indoor, false if outdoor.
     */
    public boolean getCourtType() {
        return courtType;
    }

    /**
     * Sets the type of the court.
     *
     * @param courtType true if the court is indoor, false if outdoor.
     */
    public void setCourtType(boolean courtType) {
        this.courtType = courtType;
    }

    /**
     * Gets the size of the court.
     *
     * @return the size of the court as a {@link CourtSize}.
     */
    public CourtSize getCourtSize() {
        return courtSize;
    }

    /**
     * Sets the size of the court.
     *
     * @param courtSize the size of the court to set.
     */
    public void setCourtSize(CourtSize courtSize) {
        this.courtSize = courtSize;
    }

    /**
     * Gets the maximum number of players allowed on the court.
     *
     * @return the maximum number of players.
     */
    public int getMaxPlayers() {
        return maxPlayers;
    }

    /**
     * Sets the maximum number of players allowed on the court.
     *
     * @param maxPlayers the maximum number of players to set.
     */
    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }
}
