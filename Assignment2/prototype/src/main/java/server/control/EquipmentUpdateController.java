package server.control;

import common.entity.Equipment;
import common.protocol.StatusUpdateRequest;
import common.protocol.UpdateResult;
import ocsf.server.ConnectionToClient;
import server.dao.EquipmentUpdateDAO;

import java.net.InetAddress;

/**
 * OWNER: Ayham.
 * Write side with Race Condition prevention (optimistic locking with the version column).
 * Must be safe when 3 clients call it at the same moment for the same equipment.
 *
 * OCSF runs every client on its own thread, so this method can run in parallel.
 * It keeps no shared state: the check-and-update happens inside one SQL UPDATE,
 * which the database executes atomically.
 */
public class EquipmentUpdateController {

    private final EquipmentUpdateDAO updateDAO = new EquipmentUpdateDAO();

    public UpdateResult updateStatus(StatusUpdateRequest request, ConnectionToClient client) {
        int equipmentId = request.getEquipmentId();
        String clientIp = clientIp(client);

        int rows = updateDAO.updateStatusOptimistic(request);

        if (rows == 1) {
            Equipment updated = updateDAO.findById(equipmentId);
            EventLog.logWon(clientIp, equipmentId,
                    "-> " + request.getNewStatus() + ", station " + request.getNewStationId()
                            + ", version " + request.getExpectedVersion() + " -> " + updated.getVersion());
            return UpdateResult.success(updated);
        }

        Equipment current = updateDAO.findById(equipmentId);
        if (current == null) {
            EventLog.logBlocked(clientIp, equipmentId, "equipment does not exist");
            return UpdateResult.notFound(equipmentId);
        }
        if (current.getVersion() != request.getExpectedVersion()) {
            // another client won the race
            EventLog.logBlocked(clientIp, equipmentId,
                    "expected version " + request.getExpectedVersion() + ", current version " + current.getVersion());
            return UpdateResult.conflict(equipmentId, current);
        }
        // same version, so nobody else changed it - the equipment simply is not Available
        EventLog.logBlocked(clientIp, equipmentId, "status is " + current.getStatus() + ", not Available");
        return UpdateResult.notAvailable(equipmentId, current);
    }

    private static String clientIp(ConnectionToClient client) {
        InetAddress address = client == null ? null : client.getInetAddress();
        return address == null ? "unknown" : address.getHostAddress();
    }
}
