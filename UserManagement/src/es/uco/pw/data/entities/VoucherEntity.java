package es.uco.pw.data.entities;

/**
 * Represents a voucher entity with a unique ID and the associated user ID.
 */
public class VoucherEntity {

    /** Unique identifier for the voucher. */
    private int voucherId;

    /** User ID associated with the voucher. */
    private String userId;

    /**
     * Constructs a VoucherEntity with the specified voucher ID and user ID.
     *
     * @param voucherId the unique identifier for the voucher.
     * @param userId    the ID of the user associated with the voucher.
     */
    public VoucherEntity(int voucherId, String userId) {
        this.voucherId = voucherId;
        this.userId = userId;
    }

    /**
     * @return the unique identifier of the voucher.
     */
    public int getVoucherId() {
        return voucherId;
    }

    /**
     * Sets the unique identifier for the voucher.
     *
     * @param voucherId the voucher ID to set.
     */
    public void setVoucherId(int voucherId) {
        this.voucherId = voucherId;
    }

    /**
     * @return the ID of the user associated with the voucher.
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Sets the user ID associated with the voucher.
     *
     * @param userId the user ID to set.
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }
}

