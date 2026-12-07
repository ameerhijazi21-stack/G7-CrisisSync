package client.control;

import java.io.IOException;

/**
 * SHARED FILE (Stage 0). Holds the OCSF client and the controllers for one running client app.
 * Created by the connect screen:  ClientContext ctx = ClientContext.connect(host, port);
 */
public class ClientContext {

    private final CrisisSyncClient client;
    private final EquipmentClientController equipmentController;
    private final StatusUpdateClientController statusUpdateController;

    private volatile EquipmentView equipmentView;
    private volatile StatusUpdateView statusUpdateView;

    private ClientContext(String host, int port) {
        this.equipmentController = new EquipmentClientController(this);
        this.statusUpdateController = new StatusUpdateClientController(this);
        this.client = new CrisisSyncClient(host, port, this);
    }

    /** Opens the connection. Throws IOException if the server is not reachable. */
    public static ClientContext connect(String host, int port) throws IOException {
        ClientContext ctx = new ClientContext(host, port);
        ctx.client.openConnection();
        return ctx;
    }

    public CrisisSyncClient getClient() { return client; }
    public EquipmentClientController getEquipmentController() { return equipmentController; }
    public StatusUpdateClientController getStatusUpdateController() { return statusUpdateController; }

    public EquipmentView getEquipmentView() { return equipmentView; }
    public void setEquipmentView(EquipmentView view) { this.equipmentView = view; }

    public StatusUpdateView getStatusUpdateView() { return statusUpdateView; }
    public void setStatusUpdateView(StatusUpdateView view) { this.statusUpdateView = view; }

    public void disconnect() {
        try {
            client.closeConnection();
        } catch (IOException ignored) {
            // already closed
        }
    }
}
