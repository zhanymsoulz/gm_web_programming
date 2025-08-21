package es.uco.pw.data.entities;

import java.time.LocalDate;

/**
 * Represents a user entity with attributes such as email, full name, date of birth, registration date, and password.
 */
public class UserEntity {

    /** User's email address (unique identifier). */
    private String email;

    /** Full name of the user. */
    private String fullName;

    /** User's date of birth. */
    private LocalDate dateOfBirth;

    /** Date when the user registered in the system. */
    private LocalDate registrationDate;

    /** User's password for authentication. */
    private String password;

    /**
     * Constructs a UserEntity with all necessary details except the password.
     *
     * @param email           the user's email address.
     * @param fullName        the full name of the user.
     * @param dateOfBirth     the date of birth of the user.
     * @param registrationDate the date the user registered.
     */
    public UserEntity(String email, String fullName, LocalDate dateOfBirth, LocalDate registrationDate) {
        this.email = email;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.registrationDate = registrationDate;
    }

    /**
     * Constructs a UserEntity with email and password for authentication purposes.
     *
     * @param email    the user's email address.
     * @param password the user's password.
     */
    public UserEntity(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Getters and Setters

    /**
     * @return the user's email address.
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email address to set for the user.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * @return the full name of the user.
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * @param fullName the full name to set for the user.
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * @return the date of birth of the user.
     */
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    /**
     * @param dateOfBirth the date of birth to set for the user.
     */
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    /**
     * @return the registration date of the user.
     */
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    /**
     * @param registrationDate the registration date to set for the user.
     */
    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    /**
     * @return the password of the user.
     */
    public String getPassword() {
        return password;
    }

    /**
     * @param password the password to set for the user.
     */
    public void setPassword(String password) {
        this.password = password;
    }
}
