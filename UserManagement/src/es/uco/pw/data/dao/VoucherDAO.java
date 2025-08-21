package es.uco.pw.data.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import es.uco.pw.data.common.DatabaseConnection;
import es.uco.pw.data.entities.VoucherEntity;

/**
 * DAO implementation for managing vouchers.
 * Provides methods for inserting and retrieving vouchers from the database.
 */
public class VoucherDAO implements IVoucherDAO{

    /**
     * Inserts a new voucher for a specific user.
     *
     * @param userId the ID of the user to whom the voucher is assigned
     * @return true if the voucher is successfully inserted, false otherwise
     * @throws SQLException if a database error occurs
     */
	@Override
    public boolean insertVoucher(String userId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("INSERT_VOUCHER"))) {

            statement.setString(1, userId);

            System.out.println("Executing query: " + statement);
            statement.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error inserting voucher: " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            e.printStackTrace();
            throw e; // Allowing higher layers to handle the exception
        }
    }

    /**
     * Retrieves a list of vouchers associated with a specific user.
     *
     * @param userEmail the email of the user
     * @return a list of VoucherEntity objects representing the user's vouchers
     * @throws SQLException if a database error occurs
     */
	@Override
    public List<VoucherEntity> listVouchers(String userEmail) throws SQLException {
        List<VoucherEntity> vouchers = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_VOUCHER"))) {

            statement.setString(1, userEmail);

            System.out.println("Executing query: " + statement);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    vouchers.add(new VoucherEntity(
                            rs.getInt("voucherId"), // Assuming voucherId is an INT in the DB
                            rs.getString("user")    // Assuming userEmail is a VARCHAR in the DB
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving vouchers for user: " + e.getMessage());
            e.printStackTrace();
            throw e; // Allowing higher layers to handle the exception
        }

        return vouchers;
    }
    /**
     * Retrieves a voucher by its ID.
     *
     * @param voucherId the ID of the voucher to retrieve
     * @return a VoucherEntity object representing the voucher, or null if no such voucher exists
     * @throws SQLException if a database error occurs
     */
	@Override
    public VoucherEntity getVoucher(int voucherId) throws SQLException {
        VoucherEntity voucher = null;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_VOUCHER_BY_ID"))) {

            statement.setInt(1, voucherId);

            System.out.println("Executing query: " + statement);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    voucher = new VoucherEntity(
                        rs.getInt("voucherId"),  // voucherId column from the database
                        rs.getString("user")     // user column from the database
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving voucher with ID " + voucherId + ": " + e.getMessage());
            e.printStackTrace();
            throw e; // Allow higher layers to handle the exception
        }

        return voucher;
    }

}
