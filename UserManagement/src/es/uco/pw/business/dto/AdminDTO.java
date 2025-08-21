package es.uco.pw.business.dto;

/**
 * Data Transfer Object (DTO) for Admin.
 * 
 * This class encapsulates the data for an Admin user, including their username
 * and password. It provides getter and setter methods to access and modify these fields.
 */
public class AdminDTO {
    /** The username of the admin. */
    private String username;

    /** The password of the admin. */
    private String password;

    /**
     * Constructs an AdminDTO object with the specified username and password.
     * 
     * @param username the username of the admin
     * @param password the password of the admin
     */
    public AdminDTO(String username, String password) {
        super();
        this.username = username;
        this.password = password;
    }

    /**
     * Gets the username of the admin.
     * 
     * @return the admin's username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username of the admin.
     * 
     * @param username the new username for the admin
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Gets the password of the admin.
     * 
     * @return the admin's password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password of the admin.
     * 
     * @param password the new password for the admin
     */
    public void setPassword(String password) {
        this.password = password;
    }
}
