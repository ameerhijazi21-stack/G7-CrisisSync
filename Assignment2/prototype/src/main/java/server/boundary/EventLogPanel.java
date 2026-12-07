package server.boundary;

import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import server.control.LogEntry;
import server.control.ServerEventListener;
import server.control.ServerEvents;

/**
 * OWNER: Ayham.
 * Event log on the server screen: time, client, equipment, WON / BLOCKED.
 */
public class EventLogPanel implements ServerEventListener {

    public EventLogPanel() {
        ServerEvents.addListener(this);
    }

    /** Built once by ServerMain and placed on the right side of the server window. */
    public Parent createView() {
        // TODO (Ayham): ListView<String> or TableView<LogEntry>
        return new VBox(new Label("Event log (TODO Ayham)"));
    }

    @Override
    public void eventLogged(LogEntry entry) {
        // TODO (Ayham): Platform.runLater(() -> add the entry to the list)
    }
}
