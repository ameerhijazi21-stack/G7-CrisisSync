package server.boundary;

import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import server.control.ClientInfo;
import server.control.ServerEventListener;
import server.control.ServerEvents;

/**
 * OWNER: Mohamed.
 * Server monitor: table of clients with IP, Host Name and CONNECTED / DISCONNECTED.
 */
public class ServerMonitorScreen implements ServerEventListener {

    public ServerMonitorScreen() {
        ServerEvents.addListener(this);
    }

    /** Built once by ServerMain and placed on the left side of the server window. */
    public Parent createView() {
        // TODO (Mohamed): TableView<ClientInfo> with columns IP, Host Name, Status
        return new VBox(new Label("Connected clients (TODO Mohamed)"));
    }

    @Override
    public void clientStatusChanged(ClientInfo client) {
        // TODO (Mohamed): Platform.runLater(() -> add the row, or update the existing row of this client)
    }
}
