package es.uco.pw.data.dao;

import es.uco.pw.data.entities.AdminEntity;

public interface IAdminDAO {

	/**
	 * Retrieves an admin by their username and password.
	 *
	 * @param username the admin's username
	 * @param password the admin's password
	 * @return an AdminEntity object if credentials are valid, null otherwise
	 */
	AdminEntity getAdminByCredentials(String username, String password);

}
