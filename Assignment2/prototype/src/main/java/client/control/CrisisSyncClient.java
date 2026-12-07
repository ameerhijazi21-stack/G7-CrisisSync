package client.control;

import common.entity.Equipment;
import common.protocol.Message;
import common.protocol.UpdateResult;
import ocsf.client.AbstractClient;

import java.io.IOException;
import java.util.List;

/**
 * OCSF client. SHARED FILE (Stage 0) - only routes server messages to the controllers.
 */
public class CrisisSyncClient extends AbstractClient {

    private final ClientContext context;

    public CrisisSyncClient(String host, int port, ClientContext context) {
        super(host, port);
        this.context = context;
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void handleMessageFromServer(Object msg) {
        if (!(msg instanceof Message message)) {
            return;
        }
        switch (message.getType()) {
            case EQUIPMENT_LIST ->
                    context.getEquipmentController().handleEquipmentList((List<Equipment>) message.getPayload());
            case EQUIPMENT_UPDATED ->
                    context.getStatusUpdateController().handleEquipmentUpdated((Equipment) message.getPayload());
            case UPDATE_SUCCESS, UPDATE_CONFLICT ->
                    context.getStatusUpdateController().handleUpdateResult((UpdateResult) message.getPayload());
            case ERROR ->
                    context.getEquipmentController().handleError((String) message.getPayload());
            default -> System.err.println("Unexpected message from server: " + message.getType());
        }
    }

    /** Sends a message; errors are shown through the equipment controller. */
    public void send(Message message) {
        try {
            sendToServer(message);
        } catch (IOException e) {
            context.getEquipmentController().handleError("Cannot reach server: " + e.getMessage());
        }
    }

    @Override
    protected void connectionClosed() {
        context.getEquipmentController().handleError("Disconnected from server");
    }

    @Override
    protected void connectionException(Exception exception) {
        context.getEquipmentController().handleError("Connection lost: " + exception.getMessage());
    }
}
