package es.uco.pw.business.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import es.uco.pw.business.dto.MaterialDTO;
import es.uco.pw.data.dao.MaterialDAO;
import es.uco.pw.data.entities.MaterialEntity;

/**
 * Service class for managing materials.
 * Provides methods for registering, updating, and listing materials.
 */
public class MaterialService {

    private final MaterialDAO materialDAO;

    /**
     * Constructor to initialize MaterialDAO.
     */
    public MaterialService() {
        this.materialDAO = new MaterialDAO();
    }

    /**
     * Registers a new material.
     *
     * @param materialDTO the material details to register
     * @return true if the material is successfully registered, false otherwise
     */
    public boolean registerMaterial(MaterialDTO materialDTO) {
        MaterialEntity material = materialdtoToEntityMapper(materialDTO);
        try {
            materialDAO.insertMaterial(material);
            return true;
        } catch (SQLException e) {
            System.err.println("Error in MaterialService layer while transferring DTO to Entity: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Updates the status and associated court of a material.
     *
     * @param material      the material entity to update
     * @param materialStatus the new status of the material
     * @param courtName     the associated court name
     * @return true if the material is successfully updated, false otherwise
     */
    public boolean updateMaterial(MaterialEntity material, MaterialEntity.MaterialStatus materialStatus, String courtName) {
        material.setMaterialStatus(materialStatus);
        material.setCourtName(courtName);
        return materialDAO.updateMaterial(material);
    }

    /**
     * Retrieves a material by its ID.
     *
     * @param materialId the ID of the material
     * @return the material entity if found, null otherwise
     */
    public MaterialEntity getMaterialById(String materialId) {
        return materialDAO.selectMaterialById(materialId);
    }

    /**
     * Lists all materials in the system.
     *
     * @return a list of MaterialDTO objects representing all materials
     */
    public List<MaterialDTO> listAllMaterials() {
        List<MaterialDTO> materialDTOs = new ArrayList<>();
        List<MaterialEntity> materials = materialDAO.selectAllMaterials();
		for (MaterialEntity material : materials) {
		    System.out.println(material.getMaterialId());
		    materialDTOs.add(materialEntityToDtoMapper(material));
		}
        return materialDTOs; // Return an empty list if an error occurs
    }

    /**
     * Maps a MaterialDTO to a MaterialEntity.
     *
     * @param materialDTO the MaterialDTO to map
     * @return a MaterialEntity corresponding to the provided DTO
     */
    public MaterialEntity materialdtoToEntityMapper(MaterialDTO materialDTO) {
        return new MaterialEntity(
                materialDTO.getMaterialId(),
                MaterialEntity.MaterialType.valueOf(materialDTO.getMaterialType().toUpperCase()),
                materialDTO.getMaterialUsage(),
                MaterialEntity.MaterialStatus.valueOf(materialDTO.getMaterialStatus().toUpperCase()),
                materialDTO.getCourtName()
        );
    }

    /**
     * Maps a MaterialEntity to a MaterialDTO.
     *
     * @param material the MaterialEntity to map
     * @return a MaterialDTO corresponding to the provided entity
     */
    public MaterialDTO materialEntityToDtoMapper(MaterialEntity material) {
        return new MaterialDTO(
                material.getMaterialId(),
                material.getMaterialType().toString(),
                material.getMaterialUsage(),
                material.getMaterialStatus().toString(),
                material.getCourtName()
        );
    }
}
