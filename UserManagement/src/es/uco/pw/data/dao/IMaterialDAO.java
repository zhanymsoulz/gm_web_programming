package es.uco.pw.data.dao;

import java.sql.SQLException;
import java.util.List;

import es.uco.pw.data.entities.MaterialEntity;

/**
 * Interface for data access operations related to material entities.
 */
public interface IMaterialDAO {

    /**
     * Retrieves all material entities from the database.
     *
     * @return a {@link List} of {@link MaterialEntity} objects representing all materials.
     */
    List<MaterialEntity> selectAllMaterials();

    /**
     * Retrieves a material entity by its ID.
     *
     * @param materialId the ID of the material to retrieve.
     * @return the {@link MaterialEntity} corresponding to the specified ID, or {@code null} if not found.
     */
    MaterialEntity selectMaterialById(String materialId);

    /**
     * Updates the details of an existing material in the database.
     *
     * @param material the {@link MaterialEntity} containing updated material details.
     * @return {@code true} if the material was successfully updated, {@code false} otherwise.
     */
    boolean updateMaterial(MaterialEntity material);

    /**
     * Inserts a new material record into the database.
     *
     * @param material the {@link MaterialEntity} to insert.
     * @return {@code true} if the material was successfully inserted, {@code false} otherwise.
     * @throws SQLException if a database access error occurs.
     */
    boolean insertMaterial(MaterialEntity material) throws SQLException;
}
