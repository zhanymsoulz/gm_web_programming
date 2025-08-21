package es.uco.pw.data.dao;

import es.uco.pw.data.common.DatabaseConnection;
import es.uco.pw.data.entities.MaterialEntity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO implementation for managing materials.
 * Provides methods for inserting, updating, and retrieving materials from the database.
 */
public class MaterialDAO implements IMaterialDAO {

    private final Connection connection;

    /**
     * Constructor to initialize database connection.
     */
    public MaterialDAO() {
        try {
            this.connection = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            System.err.println("Error initializing database connection: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to establish database connection.");
        }
    }

    /**
     * Inserts a new material into the database.
     *
     * @param material the material entity to insert
     * @return true if the material is successfully inserted, false otherwise
     * @throws SQLException if a database error occurs
     */
    @Override
    public boolean insertMaterial(MaterialEntity material) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("INSERT_MATERIAL"))) {
            statement.setString(1, material.getMaterialId());
            statement.setString(2, material.getMaterialType().name());
            statement.setBoolean(3, material.getMaterialUsage());
            statement.setString(4, material.getMaterialStatus().name());
            statement.setString(5, material.getCourtName());
            System.out.println("Executing query: " + statement);
            statement.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error inserting Material: " + e.getMessage());
            e.printStackTrace();
            throw e; // Propagate the exception for higher-level handling
        }
    }

    /**
     * Updates the status and associated court of a material.
     *
     * @param material the material entity with updated details
     * @return true if the material is successfully updated, false otherwise
     */
    @Override
    public boolean updateMaterial(MaterialEntity material) {
        try (PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("UPDATE_MATERIAL"))) {
            statement.setString(1, material.getMaterialStatus().name());
            statement.setString(2, material.getCourtName());
            statement.setString(3, material.getMaterialId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating Material in DAO layer: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Retrieves a material by its ID from the database.
     *
     * @param materialId the ID of the material to retrieve
     * @return the MaterialEntity object if found, null otherwise
     */
    @Override
    public MaterialEntity selectMaterialById(String materialId) {
        try (PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_MATERIAL"))) {
            statement.setString(1, materialId);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return new MaterialEntity(
                            rs.getString("materialId"),
                            MaterialEntity.MaterialType.valueOf(rs.getString("materialType").toUpperCase()),
                            rs.getBoolean("materialUsage"),
                            MaterialEntity.MaterialStatus.valueOf(rs.getString("materialStatus").toUpperCase()),
                            rs.getString("associatedCourt")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving Material by ID in DAO layer: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieves all materials from the database.
     *
     * @return a list of MaterialEntity objects representing all materials in the database
     */
    @Override
    public List<MaterialEntity> selectAllMaterials() {
        List<MaterialEntity> materials = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(SQLQueryLoader.getQuery("SELECT_ALL_MATERIAL"));
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                materials.add(new MaterialEntity(
                        rs.getString("materialId"),
                        MaterialEntity.MaterialType.valueOf(rs.getString("materialType").toUpperCase()),
                        rs.getBoolean("materialUsage"),
                        MaterialEntity.MaterialStatus.valueOf(rs.getString("materialStatus").toUpperCase()),
                        rs.getString("associatedCourt")
                ));
                System.out.println("Material retrieved: " + rs.getString("materialId"));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving all Materials in DAO layer: " + e.getMessage());
            e.printStackTrace();
        }
        return materials;
    }
}