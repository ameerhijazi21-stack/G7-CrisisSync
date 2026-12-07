package server.control;

import common.entity.Equipment;
import common.protocol.Message;
import common.protocol.MessageType;
import common.protocol.StatusUpdateRequest;
import common.protocol.UpdateResult;
import ocsf.server.AbstractServer;
import ocsf.server.ConnectionToClient;

import java.io.IOException;
import java.util.ArrayList;

/**
 * OCSF server. SHARED FILE (Stage 0) - only routes messages to the controllers.
 * Do not put business logic here; put it in your own controller.
 */
public class CrisisSyncServer extends AbstractServer {

    private final ConnectionTracker connectionTracker = new ConnectionTracker();          // Mohamed
    private final EquipmentQueryController queryController = new EquipmentQueryController(); // Mohamed
    private final EquipmentUpdateController updateController = new EquipmentUpdateController(); // Ayham
    private final BroadcastController broadcastController = new BroadcastController(this);  // Ameer

    public CrisisSyncServer(int port) {
        super(port);
    }

    @Override
    protected void handleMessageFromClient(Object msg, ConnectionToClient client) {
        if (!(msg instanceof Message message)) {
            return;
        }
        try {
            switch (message.getType()) {
                case GET_EQUIPMENT_LIST -> {
                    ArrayList<Equipment> list = new ArrayList<>(queryController.getAllEquipment());
                    client.sendToClient(new Message(MessageType.EQUIPMENT_LIST, list));
                }
                case UPDATE_STATUS -> {
                    StatusUpdateRequest request = (StatusUpdateRequest) message.getPayload();
                    UpdateResult result = updateController.updateStatus(request, client);
                    MessageType replyType = result.isSuccess() ? MessageType.UPDATE_SUCCESS : MessageType.UPDATE_CONFLICT;
                    client.sendToClient(new Message(replyType, result));
                    if (result.isSuccess()) {
                        broadcastController.broadcastUpdate(result.getEquipment());
                    }
                }
                default -> client.sendToClient(new Message(MessageType.ERROR, "Unsupported message: " + message.getType()));
            }
        } catch (IOException e) {
            System.err.println("Failed to reply to client: " + e.getMessage());
        } catch (RuntimeException e) {
            e.printStackTrace();
            try {
                client.sendToClient(new Message(MessageType.ERROR, "Server error: " + e.getMessage()));
            } catch (IOException ignored) {
                // client is gone
            }
        }
    }

    @Override
    protected void clientConnected(ConnectionToClient client) {
        connectionTracker.clientConnected(client);
    }

    @Override
    protected synchronized void clientDisconnected(ConnectionToClient client) {
        connectionTracker.clientDisconnected(client);
    }

    @Override
    protected synchronized void clientException(ConnectionToClient client, Throwable exception) {
        connectionTracker.clientDisconnected(client);
    }

    @Override
    protected void serverStarted() {
        System.out.println("CrisisSync server listening on port " + getPort());
    }

    @Override
    protected void serverStopped() {
        System.out.println("CrisisSync server stopped");
    }
}
