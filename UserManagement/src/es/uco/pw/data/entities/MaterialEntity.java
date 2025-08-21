package es.uco.pw.data.entities;

/**
 * Represents a material entity with attributes such as ID, type, usage, status, and associated court.
 */
public class MaterialEntity {

    /**
     * Enum representing the type of material.
     * Possible values:
     * - BALL
     * - BASKET
     * - CONE
     */
    public enum MaterialType {
        BALL, BASKET, CONE
    }

    /**
     * Enum representing the status of the material.
     * Possible values:
     * - AVAILABLE
     * - RESERVED
     * - BAD_CONDITION
     */
    public enum MaterialStatus {
        AVAILABLE, RESERVED, BAD_CONDITION
    }

    /** Unique identifier for the material. */
    private String materialId;

    /** Type of the material (e.g., BALL, BASKET, CONE). */
    private MaterialType materialType;

    /** Usage of the material. True for indoor use, false for outdoor use. */
    private boolean materialUsage;

    /** Status of the material (e.g., AVAILABLE, RESERVED, BAD_CONDITION). */
    private MaterialStatus materialStatus;

    /** The name of the court associated with this material (optional). */
    private String courtName;

    /**
     * Constructs a new MaterialEntity with the specified attributes.
     *
     * @param materialId     the unique ID of the material.
     * @param materialType   the type of the material.
     * @param materialUsage  the usage of the material (true for indoor, false for outdoor).
     * @param materialStatus the status of the material.
     */
    public MaterialEntity(String materialId, MaterialType materialType, boolean materialUsage, MaterialStatus materialStatus) {
        this.materialId = materialId;
        this.materialType = materialType;
        this.materialUsage = materialUsage;
        this.materialStatus = materialStatus;
    }

    /**
     * Constructs a new MaterialEntity with the specified attributes, including the associated court.
     *
     * @param materialId     the unique ID of the material.
     * @param materialType   the type of the material.
     * @param materialUsage  the usage of the material (true for indoor, false for outdoor).
     * @param materialStatus the status of the material.
     * @param courtName      the name of the associated court.
     */
    public MaterialEntity(String materialId, MaterialType materialType, boolean materialUsage,
                          MaterialStatus materialStatus, String courtName) {
        this.materialId = materialId;
        this.materialType = materialType;
        this.materialUsage = materialUsage;
        this.materialStatus = materialStatus;
        this.courtName = courtName;
    }

    /**
     * Gets the unique ID of the material.
     *
     * @return the material ID.
     */
    public String getMaterialId() {
        return materialId;
    }

    /**
     * Sets the unique ID of the material.
     *
     * @param materialId the material ID to set.
     */
    public void setMaterialId(String materialId) {
        this.materialId = materialId;
    }

    /**
     * Gets the type of the material.
     *
     * @return the material type.
     */
    public MaterialType getMaterialType() {
        return materialType;
    }

    /**
     * Sets the type of the material.
     *
     * @param materialType the material type to set.
     */
    public void setMaterialType(MaterialType materialType) {
        this.materialType = materialType;
    }

    /**
     * Gets the usage of the material.
     *
     * @return true if the material is for indoor use, false otherwise.
     */
    public boolean getMaterialUsage() {
        return materialUsage;
    }

    /**
     * Sets the usage of the material.
     *
     * @param materialUsage true for indoor use, false for outdoor use.
     */
    public void setMaterialUsage(boolean materialUsage) {
        this.materialUsage = materialUsage;
    }

    /**
     * Gets the status of the material.
     *
     * @return the material status.
     */
    public MaterialStatus getMaterialStatus() {
        return materialStatus;
    }

    /**
     * Sets the status of the material.
     *
     * @param materialStatus the material status to set.
     */
    public void setMaterialStatus(MaterialStatus materialStatus) {
        this.materialStatus = materialStatus;
    }

    /**
     * Gets the name of the court associated with the material.
     *
     * @return the associated court name, or null if no court is associated.
     */
    public String getCourtName() {
        return courtName;
    }

    /**
     * Sets the name of the court associated with the material.
     *
     * @param courtName the associated court name to set.
     */
    public void setCourtName(String courtName) {
        this.courtName = courtName;
    }

    /**
     * Returns a string representation of the material.
     *
     * @return a string containing the material's ID, type, usage, and status.
     */
    @Override
    public String toString() {
        return "Material ID: " + materialId + ", Type: " + materialType + ", Usage: " +
                (materialUsage ? "Indoor" : "Outdoor") + ", Status: " + materialStatus;
    }
}
