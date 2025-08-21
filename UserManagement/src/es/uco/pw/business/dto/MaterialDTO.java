package es.uco.pw.business.dto;

import es.uco.pw.data.entities.MaterialEntity.MaterialStatus;
import es.uco.pw.data.entities.MaterialEntity.MaterialType;

/**
 * Data Transfer Object (DTO) for Material.
 * 
 * This class encapsulates the data for a material, including its ID, type, usage,
 * status, and optionally the court it's associated with. It provides getter and 
 * setter methods for accessing and modifying these fields.
 */
public class MaterialDTO {

    /** The unique identifier for the material. */
    private String materialId;

    /** The type of material (e.g., BALL, BASKET, CONE). */
    private String materialType;

    /** Indicates whether the material is for indoor or outdoor use (true for indoor, false for outdoor). */
    private boolean materialUsage;

    /** The current status of the material (e.g., AVAILABLE, RESERVED, BAD_CONDITION). */
    private String materialStatus;

    /** The name of the court associated with the material (optional). */
    private String courtName;

    /**
     * Constructs a MaterialDTO object with the specified properties.
     * 
     * @param materialId    the unique identifier for the material
     * @param materialType  the type of material
     * @param materialUsage true if the material is for indoor use, false otherwise
     * @param materialStatus the current status of the material
     */
    public MaterialDTO(String materialId, String materialType, boolean materialUsage, String materialStatus) {
        this.materialId = materialId;
        this.materialType = materialType;
        this.materialUsage = materialUsage;
        this.materialStatus = materialStatus;
    }

    /**
     * Constructs a MaterialDTO object with the specified properties, including the associated court.
     * 
     * @param materialId    the unique identifier for the material
     * @param materialType  the type of material
     * @param materialUsage true if the material is for indoor use, false otherwise
     * @param materialStatus the current status of the material
     * @param courtName     the name of the associated court
     */
    public MaterialDTO(String materialId, String materialType, boolean materialUsage, String materialStatus, String courtName) {
        this.materialId = materialId;
        this.materialType = materialType;
        this.materialUsage = materialUsage;
        this.materialStatus = materialStatus;
        this.courtName = courtName;
    }

    /**
     * Gets the unique identifier for the material.
     * 
     * @return the material ID
     */
    public String getMaterialId() {
        return materialId;
    }

    /**
     * Sets the unique identifier for the material.
     * 
     * @param materialId the new material ID
     */
    public void setMaterialId(String materialId) {
        this.materialId = materialId;
    }

    /**
     * Gets the type of the material.
     * 
     * @return the material type
     */
    public String getMaterialType() {
        return materialType;
    }

    /**
     * Sets the type of the material.
     * 
     * @param materialType the new material type
     */
    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    /**
     * Gets the usage of the material.
     * 
     * @return true if the material is for indoor use, false otherwise
     */
    public boolean getMaterialUsage() {
        return materialUsage;
    }

    /**
     * Sets the usage of the material.
     * 
     * @param materialUsage true for indoor use, false for outdoor use
     */
    public void setMaterialUsage(boolean materialUsage) {
        this.materialUsage = materialUsage;
    }

    /**
     * Gets the status of the material.
     * 
     * @return the material status
     */
    public String getMaterialStatus() {
        return materialStatus;
    }

    /**
     * Sets the status of the material.
     * 
     * @param materialStatus the new material status
     */
    public void setMaterialStatus(String materialStatus) {
        this.materialStatus = materialStatus;
    }

    /**
     * Gets the name of the associated court (if any).
     * 
     * @return the name of the associated court, or null if not associated
     */
    public String getCourtName() {
        return courtName;
    }

    /**
     * Sets the name of the associated court.
     * 
     * @param courtName the name of the associated court
     */
    public void setCourtName(String courtName) {
        this.courtName = courtName;
    }

    /**
     * Returns a string representation of the MaterialDTO object.
     * 
     * @return a string containing the material's details
     */
    @Override
    public String toString() {
        return "Material ID: " + materialId + ", Type: " + materialType + ", Usage: " +
               (materialUsage ? "Indoor" : "Outdoor") + ", Status: " + materialStatus;
    }
}
