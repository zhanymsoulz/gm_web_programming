package es.uco.pw.business.service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

import es.uco.pw.business.dto.UserDTO;
import es.uco.pw.data.dao.UserDAO;
import es.uco.pw.data.entities.UserEntity;

/**
 * Service class for managing users.
 * Provides methods for registering, modifying, deleting, and retrieving users.
 */
public class UserService {

    private final UserDAO userDAO;

    /**
     * Constructor to initialize UserDAO.
     */
    public UserService() {
        this.userDAO = new UserDAO();
    }

    /**
     * Registers a new user.
     *
     * @param userDTO the details of the user to register
     * @return true if registration is successful, false otherwise
     */
    public boolean registerUser(UserDTO userDTO) {
        if (isUserRegistered(userDTO.getEmail())) {
            System.out.println("User already registered.");
            return false;
        }

        if (userDTO.getBirthDate().isAfter(LocalDate.now())) {
            System.out.println("Birthday cannot be a future date.");
            return false;
        }

        UserEntity userEntity = new UserEntity(userDTO.getEmail(), userDTO.getName(),
                userDTO.getBirthDate(), userDTO.getRegistrationDate());

        try {
            userDAO.insertUser(userEntity);
            return true;
        } catch (SQLException e) {
            System.err.println("Error registering user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Modifies an existing user's details.
     *
     * @param email           the email of the user to modify
     * @param updatedUserDTO  the updated user details
     * @return true if modification is successful, false otherwise
     */
    public boolean modifyUser(String email, UserDTO updatedUserDTO) {
        UserEntity updatedUser = new UserEntity(
                updatedUserDTO.getEmail(),
                updatedUserDTO.getName(),
                updatedUserDTO.getBirthDate(),
                updatedUserDTO.getRegistrationDate()
        );

        try {
            return userDAO.updateUser(updatedUser);
        } catch (SQLException e) {
            System.err.println("Error modifying user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Deletes a user by email.
     *
     * @param email the email of the user to delete
     * @return true if deletion is successful, false otherwise
     */
    public boolean deleteUser(String email) {
        try {
            return userDAO.deleteUser(email);
        } catch (SQLException e) {
            System.err.println("Error deleting user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Retrieves a list of all users.
     *
     * @return a list of UserDTO objects representing all users
     */
    public List<UserDTO> listUsers() {
        List<UserDTO> userDTOs = new ArrayList<>();
        List<UserEntity> users = userDAO.selectAllUsers();

        for (UserEntity user : users) {
            UserDTO userDTO = new UserDTO(
                    user.getFullName(),
                    user.getEmail(),
                    user.getDateOfBirth(),
                    user.getRegistrationDate()
            );
            userDTOs.add(userDTO);
        }
        return userDTOs;
    }

    /**
     * Retrieves a user by email.
     *
     * @param email the email of the user to retrieve
     * @return a UserDTO object representing the user, or null if not found
     */
    public UserDTO getUserByEmail(String email) {
        UserEntity user = userDAO.selectUser(email);

        if (user != null) {
            return new UserDTO(
                    user.getFullName(),
                    user.getEmail(),
                    user.getDateOfBirth(),
                    user.getRegistrationDate()
            );
        }
        return null;
    }

    /**
     * Checks if a user is registered.
     *
     * @param email the email of the user to check
     * @return true if the user is registered, false otherwise
     */
    public boolean isUserRegistered(String email) {
        UserEntity user = userDAO.selectUser(email);
        return user != null;
    }

    /**
     * Calculates the seniority (in years) of a user based on their registration date.
     *
     * @param user the user whose seniority to calculate
     * @return the number of years since the user's registration date
     */
    public int calculateSeniority(UserDTO user) {
        return Period.between(user.getRegistrationDate(), LocalDate.now()).getYears();
    }

    /**
     * Checks if a user is an adult.
     *
     * @param birthDate the birth date of the user
     * @return true if the user is 18 years or older, false otherwise
     */
    public boolean isAdult(LocalDate birthDate) {
        return Period.between(birthDate, LocalDate.now()).getYears() >= 18;
    }
}

