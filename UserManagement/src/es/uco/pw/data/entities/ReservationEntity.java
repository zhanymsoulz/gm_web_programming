package es.uco.pw.data.entities;

import java.time.LocalDate;

/**
 * Represents a reservation entity with various attributes related to a reservation such as user details,
 * court information, reservation type, duration, pricing, and additional session or package details.
 */
public class ReservationEntity {

    /** Unique identifier for the reservation. */
    private int reservationId;

    /** Identifier of the user associated with the reservation. */
    private String userId;

    /** Type of reservation (e.g., ADULT, CHILDREN, FAMILY). */
    private String reservationType;

    /** Number of adults included in the reservation. */
    private int numberOfAdults;

    /** Number of children included in the reservation. */
    private int numberOfChildren;

    /** Name of the court associated with the reservation. */
    private String courtName;

    /** Duration of the reservation in minutes. */
    private int duration;

    /** Total price for the reservation. */
    private float price;

    /** Discount applied to the reservation. */
    private float discount;

    /** Date of the reservation. */
    private LocalDate reservationDate;

    /** Identifier of the package associated with the reservation, if any. */
    private int packageId;

    /** Session number associated with the reservation, if applicable. */
    private int sessionNumber;

    /** Default constructor. */
    public ReservationEntity() {
        super();
    }

    /**
     * Constructs a ReservationEntity with basic reservation details.
     *
     * @param userId          the user ID associated with the reservation.
     * @param reservationType the type of the reservation.
     * @param numberOfAdults  the number of adults included in the reservation.
     * @param numberOfChildren the number of children included in the reservation.
     * @param courtName       the name of the court associated with the reservation.
     * @param duration        the duration of the reservation in minutes.
     * @param price           the total price of the reservation.
     * @param discount        the discount applied to the reservation.
     * @param reservationDate the date of the reservation.
     */
    public ReservationEntity(String userId, String reservationType, int numberOfAdults, int numberOfChildren,
                             String courtName, int duration, float price, float discount, LocalDate reservationDate) {
        this.userId = userId;
        this.reservationType = reservationType;
        this.numberOfAdults = numberOfAdults;
        this.numberOfChildren = numberOfChildren;
        this.courtName = courtName;
        this.duration = duration;
        this.price = price;
        this.discount = discount;
        this.reservationDate = reservationDate;
    }

    /**
     * Constructs a ReservationEntity with full reservation details, including package and session information.
     *
     * @param reservationId   the unique ID for the reservation.
     * @param userId          the user ID associated with the reservation.
     * @param reservationType the type of the reservation.
     * @param numberOfAdults  the number of adults included in the reservation.
     * @param numberOfChildren the number of children included in the reservation.
     * @param courtName       the name of the court associated with the reservation.
     * @param duration        the duration of the reservation in minutes.
     * @param price           the total price of the reservation.
     * @param discount        the discount applied to the reservation.
     * @param reservationDate the date of the reservation.
     * @param packageId       the ID of the package associated with the reservation.
     * @param sessionNumber   the session number associated with the reservation.
     */
    public ReservationEntity(int reservationId, String userId, String reservationType, int numberOfAdults,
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

    // Getters and Setters

    /** @return the unique reservation ID. */
    public int getReservationId() {
        return reservationId;
    }

    /** @param reservationId the reservation ID to set. */
    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    /** @return the user ID associated with the reservation. */
    public String getUserId() {
        return userId;
    }

    /** @param userId the user ID to set. */
    public void setUserId(String userId) {
        this.userId = userId;
    }

    /** @return the type of reservation. */
    public String getReservationType() {
        return reservationType;
    }

    /** @param reservationType the type of reservation to set. */
    public void setReservationType(String reservationType) {
        this.reservationType = reservationType;
    }

    /** @return the number of adults included in the reservation. */
    public int getNumberOfAdults() {
        return numberOfAdults;
    }

    /** @param numberOfAdults the number of adults to set. */
    public void setNumberOfAdults(int numberOfAdults) {
        this.numberOfAdults = numberOfAdults;
    }

    /** @return the number of children included in the reservation. */
    public int getNumberOfChildren() {
        return numberOfChildren;
    }

    /** @param numberOfChildren the number of children to set. */
    public void setNumberOfChildren(int numberOfChildren) {
        this.numberOfChildren = numberOfChildren;
    }

    /** @return the name of the court associated with the reservation. */
    public String getCourtName() {
        return courtName;
    }

    /** @param courtName the court name to set. */
    public void setCourtName(String courtName) {
        this.courtName = courtName;
    }

    /** @return the duration of the reservation in minutes. */
    public int getDuration() {
        return duration;
    }

    /** @param duration the reservation duration to set. */
    public void setDuration(int duration) {
        this.duration = duration;
    }

    /** @return the total price for the reservation. */
    public float getPrice() {
        return price;
    }

    /** @param price the reservation price to set. */
    public void setPrice(float price) {
        this.price = price;
    }

    /** @return the discount applied to the reservation. */
    public float getDiscount() {
        return discount;
    }

    /** @param discount the reservation discount to set. */
    public void setDiscount(float discount) {
        this.discount = discount;
    }

    /** @return the reservation date. */
    public LocalDate getReservationDate() {
        return reservationDate;
    }

    /** @param reservationDate the reservation date to set. */
    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }

    /** @return the package ID associated with the reservation. */
    public int getPackageId() {
        return packageId;
    }

    /** @param packageId the package ID to set. */
    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    /** @return the session number associated with the reservation. */
    public int getSessionNumber() {
        return sessionNumber;
    }

    /** @param sessionNumber the session number to set. */
    public void setSessionNumber(int sessionNumber) {
        this.sessionNumber = sessionNumber;
    }
}
