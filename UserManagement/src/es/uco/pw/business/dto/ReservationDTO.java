package es.uco.pw.business.dto;

import java.time.LocalDate;

/**
 * Data Transfer Object (DTO) for Reservation.
 * 
 * This class encapsulates the details of a reservation, including user information,
 * reservation type, court details, and additional booking-related data.
 */
public class ReservationDTO {

    /** Unique identifier for the reservation. */
    private int reservationId;

    /** The ID of the user making the reservation. */
    private String userId;

    /** Type of reservation (e.g., ADULT, CHILDREN, FAMILY). */
    private String reservationType;

    /** Number of adults included in the reservation. */
    private int numberOfAdults;

    /** Number of children included in the reservation. */
    private int numberOfChildren;

    /** Name of the court reserved. */
    private String courtName;

    /** Duration of the reservation in minutes. */
    private int duration;

    /** Total price of the reservation. */
    private float price;

    /** Discount applied to the reservation. */
    private float discount;

    /** Date of the reservation. */
    private LocalDate reservationDate;

    /** Identifier for the package (if applicable). */
    private int packageId;

    /** Number of the session (if applicable). */
    private int sessionNumber;

    /**
     * Constructs a ReservationDTO with all properties.
     * 
     * @param reservationId   unique identifier for the reservation
     * @param userId          the ID of the user making the reservation
     * @param reservationType type of reservation (e.g., ADULT, CHILDREN, FAMILY)
     * @param numberOfAdults  number of adults included
     * @param numberOfChildren number of children included
     * @param courtName       name of the court reserved
     * @param duration        duration of the reservation in minutes
     * @param price           total price of the reservation
     * @param discount        discount applied to the reservation
     * @param reservationDate date of the reservation
     * @param packageId       identifier for the package (if applicable)
     * @param sessionNumber   number of the session (if applicable)
     */
    public ReservationDTO(int reservationId, String userId, String reservationType, int numberOfAdults,
                          int numberOfChildren, String courtName, int duration, float price, float discount,
                          LocalDate reservationDate, int packageId, int sessionNumber) {
        this.reservationId = reservationId;
        this.userId = userId;
        this.reservationType = reservationType;
        this.numberOfAdults = numberOfAdults;
        this.numberOfChildren = numberOfChildren;
        this.courtName = courtName;
        this.duration = duration;
        this.price = price;
        this.discount = discount;
        this.reservationDate = reservationDate;
        this.packageId = packageId;
        this.sessionNumber = sessionNumber;
    }

    /**
     * Constructs a ReservationDTO without package and session details.
     * 
     * @param userId          the ID of the user making the reservation
     * @param reservationType type of reservation (e.g., ADULT, CHILDREN, FAMILY)
     * @param numberOfAdults  number of adults included
     * @param numberOfChildren number of children included
     * @param courtName       name of the court reserved
     * @param duration        duration of the reservation in minutes
     * @param reservationDate date of the reservation
     */
    public ReservationDTO(String userId, String reservationType, int numberOfAdults, int numberOfChildren,
                          String courtName, int duration, LocalDate reservationDate) {
        this.userId = userId;
        this.reservationType = reservationType;
        this.numberOfAdults = numberOfAdults;
        this.numberOfChildren = numberOfChildren;
        this.courtName = courtName;
        this.duration = duration;
        this.reservationDate = reservationDate;
    }

    /**
     * Constructs a ReservationDTO with package and session details.
     * 
     * @param userId          the ID of the user making the reservation
     * @param reservationType type of reservation (e.g., ADULT, CHILDREN, FAMILY)
     * @param numberOfAdults  number of adults included
     * @param numberOfChildren number of children included
     * @param courtName       name of the court reserved
     * @param duration        duration of the reservation in minutes
     * @param reservationDate date of the reservation
     * @param packageId       identifier for the package (if applicable)
     * @param sessionNumber   number of the session (if applicable)
     */
    public ReservationDTO(String userId, String reservationType, int numberOfAdults, int numberOfChildren,
                          String courtName, int duration, LocalDate reservationDate, int packageId, int sessionNumber) {
        this.userId = userId;
        this.reservationType = reservationType;
        this.numberOfAdults = numberOfAdults;
        this.numberOfChildren = numberOfChildren;
        this.courtName = courtName;
        this.duration = duration;
        this.reservationDate = reservationDate;
        this.packageId = packageId;
        this.sessionNumber = sessionNumber;
    }

    // Getters and setters with Javadoc comments omitted for brevity.

    /**
     * Returns the reservation ID.
     * @return the reservation ID
     */
    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getReservationType() {
        return reservationType;
    }

    public void setReservationType(String reservationType) {
        this.reservationType = reservationType;
    }

    public int getNumberOfAdults() {
        return numberOfAdults;
    }

    public void setNumberOfAdults(int numberOfAdults) {
        this.numberOfAdults = numberOfAdults;
    }

    public int getNumberOfChildren() {
        return numberOfChildren;
    }

    public void setNumberOfChildren(int numberOfChildren) {
        this.numberOfChildren = numberOfChildren;
    }

    public String getCourtName() {
        return courtName;
    }

    public void setCourtName(String courtName) {
        this.courtName = courtName;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public float getDiscount() {
        return discount;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }

    public int getPackageId() {
        return packageId;
    }

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public int getSessionNumber() {
        return sessionNumber;
    }

    public void setSessionNumber(int sessionNumber) {
        this.sessionNumber = sessionNumber;
    }
}
