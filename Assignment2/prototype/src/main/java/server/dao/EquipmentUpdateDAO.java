package server.dao;

import common.entity.Equipment;
import common.protocol.StatusUpdateRequest;

/**
 * OWNER: Ayham.
 * Write queries on the Equipment table with optimistic locking.
 */
public class EquipmentUpdateDAO {

    /**
     * @return number of rows changed: 1 = this client won, 0 = conflict (someone else changed it first)
     */
    public int updateStatusOptimistic(StatusUpdateRequest request) {
        // TODO (Ayham): PreparedStatement:
        //  UPDATE Equipment
        //  SET status = ?, current_station_id = ?, version = version + 1, last_status_update = NOW()
        //  WHERE equipment_id = ? AND version = ?
        //  return executeUpdate();
        return 0;
    }

    /** Reads one row - used after the update to return the fresh row (or the current row on conflict). */
    public Equipment findById(int equipmentId) {
        // TODO (Ayham): SELECT * FROM Equipment WHERE equipment_id = ?
        return null;
    }
}
