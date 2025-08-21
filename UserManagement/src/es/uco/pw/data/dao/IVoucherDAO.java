package es.uco.pw.data.dao;

import java.sql.SQLException;
import java.util.List;

import es.uco.pw.data.entities.VoucherEntity;

public interface IVoucherDAO {

	/**
	 * Inserts a new voucher for a specific user.
	 *
	 * @param userId the ID of the user to whom the voucher is assigned
	 * @return true if the voucher is successfully inserted, false otherwise
	 * @throws SQLException if a database error occurs
	 */
	boolean insertVoucher(String userId) throws SQLException;

	/**
	 * Retrieves a voucher by its ID.
	 *
	 * @param voucherId the ID of the voucher to retrieve
	 * @return a VoucherEntity object representing the voucher, or null if no such voucher exists
	 * @throws SQLException if a database error occurs
	 */
	VoucherEntity getVoucher(int voucherId) throws SQLException;

	/**
	 * Retrieves a list of vouchers associated with a specific user.
	 *
	 * @param userEmail the email of the user
	 * @return a list of VoucherEntity objects representing the user's vouchers
	 * @throws SQLException if a database error occurs
	 */
	List<VoucherEntity> listVouchers(String userEmail) throws SQLException;

}
