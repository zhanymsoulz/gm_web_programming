package es.uco.pw.data.entities;

/**
 * Represents an Admin entity with username and password.
 */
public class AdminEntity {

    /** The username of the admin. */
    private String username;

    /** The password of the admin. */
    private String password;

    /**
     * Gets the username of the admin.
     *
     * @return the username of the admin.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username of the admin.
     *
     * @param username the username to set.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Gets the password of the admin.
     *
     * @return the password of the admin.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password of the admin.
     *
     * @param password the password to set.
     */
    public void setPassword(String password) {
        this.password = password;
    }
}
