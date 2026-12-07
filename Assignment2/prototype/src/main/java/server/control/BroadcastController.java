package server.control;

import common.entity.Equipment;
import common.protocol.Message;
import common.protocol.MessageType;
import ocsf.server.AbstractServer;

/**
 * OWNER: Ameer.
 * Sends an updated equipment row to ALL connected clients (live sync).
 * CrisisSyncServer calls it only after a successful update, so a blocked
 * (conflict) attempt never reaches the other clients.
 */
public class BroadcastController {

    private final AbstractServer server;

    public BroadcastController(AbstractServer server) {
        this.server = server;
    }

    /**
     * Pushes the new row to every client, including the one that made the change,
     * so all tables show the same version.
     */
    public void broadcastUpdate(Equipment updated) {
        if (updated == null) {
            return;
        }
        server.sendToAllClients(new Message(MessageType.EQUIPMENT_UPDATED, updated));
        System.out.println("Broadcast EQUIPMENT_UPDATED: " + updated);
    }
}
