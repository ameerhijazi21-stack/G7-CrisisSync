package server.dao;

import common.entity.Equipment;
import common.entity.EquipmentStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * OWNER: Mohamed.
 * Read queries on the Equipment table (PreparedStatement only).
 */
public class EquipmentDAO {

    private static final String FIND_ALL_SQL =
            "SELECT equipment_id, equipment_type, status, current_station_id, engine_hours, "
                    + "last_status_update, version FROM Equipment ORDER BY equipment_id";

    /**
     * Reads every row of the Equipment table, ordered by id.
     *
     * @throws IllegalStateException if the database cannot be read (the server turns it into an ERROR message)
     */
    public List<Equipment> findAll() {
        List<Equipment> result = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(FIND_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Cannot read the Equipment table: " + e.getMessage(), e);
        }
        return result;
    }

    /** One ResultSet row -> one Equipment object. */
    static Equipment mapRow(ResultSet rs) throws SQLException {
        Timestamp lastUpdate = rs.getTimestamp("last_status_update");
        return new Equipment(
                rs.getInt("equipment_id"),
                rs.getString("equipment_type"),
                EquipmentStatus.fromDbValue(rs.getString("status")),
                rs.getInt("current_station_id"),
                rs.getInt("engine_hours"),
                lastUpdate == null ? null : lastUpdate.toLocalDateTime(),
                rs.getInt("version"));
    }
}
