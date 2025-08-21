package es.uco.pw.business.dto;

import java.time.LocalDate;
import java.time.Period;

/**
 * Data Transfer Object (DTO) for User.
 * 
 * This class represents a user with details such as email, name, birth date,
 * and registration date.
 */
public class UserDTO {

    /** The email address of the user. */
    private String email;

    /** The name of the user. */
    private String name;

    /** The birth date of the user. */
    private LocalDate birthDate;

    /** The registration date of the user. */
    private LocalDate registrationDate;

    /**
     * Default constructor.
     */
    public UserDTO() {
    }

    /**
     * Constructs a UserDTO with the specified email, name, and birth date.
     * 
     * The registration date is automatically set to the current date.
     * 
     * @param email     the email address of the user
     * @param name      the name of the user
     * @param birthDate the birth date of the user
     */
    public UserDTO(String email, String name, LocalDate birthDate) {
        this.email = email;
        this.name = name;
        this.birthDate = birthDate;
        this.registrationDate = LocalDate.now();
    }

    /**
     * Constructs a UserDTO with all fields specified.
     * 
     * @param email            the email address of the user
     * @param name             the name of the user
     * @param birthDate        the birth date of the user
     * @param registrationDate the registration date of the user
     */
    public UserDTO(String email, String name, LocalDate birthDate, LocalDate registrationDate) {
        this.email = email;
        this.name = name;
        this.birthDate = birthDate;
        this.registrationDate = registrationDate;
    }

    /**
     * Gets the email address of the user.
     * 
     * @return the email address of the user
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address of the user.
     * 
     * @param email the email address to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the name of the user.
     * 
     * @return the name of the user
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the user.
     * 
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the birth date of the user.
     * 
     * @return the birth date of the user
     */
    public LocalDate getBirthDate() {
        return birthDate;
    }

    /**
     * Sets the birth date of the user.
     * 
     * @param birthDate the birth date to set
     */
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    /**
     * Gets the registration date of the user.
     * 
     * @return the registration date of the user
     */
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    /**
     * Sets the registration date of the user.
     * 
     * @param registrationDate the registration date to set
     */
    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    /**
     * Calculates the user's seniority in years since registration.
     * 
     * @return the number of years since registration
     */
    public int calculateSeniority() {
        LocalDate currentDate = LocalDate.now();
        return Period.between(registrationDate, currentDate).getYears();
    }

    /**
     * Returns a string representation of the UserDTO object.
     * 
     * @return a string representation of the UserDTO object
     */
    @Override
    public String toString() {
        return "UserDTO [name=" + name + ", email=" + email + ", dateOfBirth=" + birthDate 
                + ", registrationDate=" + registrationDate + "]";
    }
}
