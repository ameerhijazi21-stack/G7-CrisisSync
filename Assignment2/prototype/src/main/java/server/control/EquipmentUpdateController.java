package server.control;

import common.entity.Equipment;
import common.protocol.StatusUpdateRequest;
import common.protocol.UpdateResult;
import ocsf.server.ConnectionToClient;

import java.time.LocalDateTime;

/**
 * OWNER: Ayham.
 * Write side with Race Condition prevention (optimistic locking with the version column).
 * Must be safe when 3 clients call it at the same moment for the same equipment.
 */
public class EquipmentUpdateController {

    public UpdateResult updateStatus(StatusUpdateRequest request, ConnectionToClient client) {
        // TODO (Ayham):
        //  1. int rows = new EquipmentUpdateDAO().updateStatusOptimistic(request);
        //  2. rows == 1 -> load the updated row, EventLog.logWon(...), return UpdateResult.success(updated)
        //  3. rows == 0 -> EventLog.logBlocked(...), return UpdateResult.conflict(id, currentRow)
        //
        // TEMPORARY STUB so Ameer can test the broadcast before this is done:
        // always "succeeds" and returns the requested values. Delete when implementing.
        Equipment fake = new Equipment(request.getEquipmentId(), "Unknown", request.getNewStatus(),
                request.getNewStationId(), 0, LocalDateTime.now(), request.getExpectedVersion() + 1);
        return UpdateResult.success(fake);
    }
}
