package server.dao;

import common.entity.Equipment;
import common.protocol.StatusUpdateRequest;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * OWNER: Ayham.
 * Write queries on the Equipment table with optimistic locking.
 *
 * Race Condition prevention (as in the assignment): the UPDATE succeeds only if the equipment is
 * still Available and still has the version the client saw, and increases the version in the
 * same statement. MySQL (InnoDB) locks the row while it runs, so when
 * several clients send the same expected version at the same moment, only the first UPDATE
 * matches; the others find a newer version and change 0 rows.
 */
public class EquipmentUpdateDAO {

    private static final String UPDATE_OPTIMISTIC_SQL =
            "UPDATE Equipment "
                    + "SET status = ?, current_station_id = ?, version = version + 1, last_status_update = NOW() "
                    + "WHERE equipment_id = ? AND status = 'Available' AND version = ?";

    private static final String FIND_BY_ID_SQL =
            "SELECT equipment_id, equipment_type, status, current_station_id, engine_hours, "
                    + "last_status_update, version FROM Equipment WHERE equipment_id = ?";

    /**
     * @return number of rows changed: 1 = this client won,
     *         0 = conflict (someone else changed it first, or the equipment is not Available)
     * @throws IllegalStateException if the database cannot be reached (the server turns it into an ERROR message)
     */
    public int updateStatusOptimistic(StatusUpdateRequest request) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_OPTIMISTIC_SQL)) {
            ps.setString(1, request.getNewStatus().getDbValue());
            ps.setInt(2, request.getNewStationId());
            ps.setInt(3, request.getEquipmentId());
            ps.setInt(4, request.getExpectedVersion());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Cannot update equipment " + request.getEquipmentId()
                    + ": " + e.getMessage(), e);
        }
    }

    /** Reads one row - used after the update to return the fresh row (or the current row on conflict). */
    public Equipment findById(int equipmentId) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(FIND_BY_ID_SQL)) {
            ps.setInt(1, equipmentId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? EquipmentDAO.mapRow(rs) : null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Cannot read equipment " + equipmentId + ": " + e.getMessage(), e);
        }
    }
}
