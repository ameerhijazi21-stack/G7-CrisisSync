package server.control;

import common.entity.Equipment;
import ocsf.server.AbstractServer;

/**
 * OWNER: Ameer.
 * Sends an updated equipment row to ALL connected clients (live sync).
 * CrisisSyncServer calls it only after a successful update.
 */
public class BroadcastController {

    private final AbstractServer server;

    public BroadcastController(AbstractServer server) {
        this.server = server;
    }

    public void broadcastUpdate(Equipment updated) {
        // TODO (Ameer): server.sendToAllClients(new Message(MessageType.EQUIPMENT_UPDATED, updated));
    }
}
