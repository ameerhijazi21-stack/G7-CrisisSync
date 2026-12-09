package server.boundary;

import javafx.application.Platform;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import server.control.LogEntry;
import server.control.ServerEventListener;
import server.control.ServerEvents;

import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * OWNER: Ayham.
 * Event log on the server screen: time, client, equipment, WON / BLOCKED.
 */
public class EventLogPanel implements ServerEventListener {

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final TableView<LogEntry> table = new TableView<>();
    private final Label countLabel = new Label("Won: 0   Blocked: 0");
    private int won;
    private int blocked;

    public EventLogPanel() {
        ServerEvents.addListener(this);
    }

    /** Built once by ServerMain and placed on the right side of the server window. */
    public Parent createView() {
        TableColumn<LogEntry, String> timeCol = new TableColumn<>("Time");
        timeCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTime().format(TIME)));
        timeCol.setPrefWidth(70);

        TableColumn<LogEntry, String> clientCol = new TableColumn<>("Client");
        clientCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getClientIp()));
        clientCol.setPrefWidth(95);

        TableColumn<LogEntry, Integer> equipmentCol = new TableColumn<>("Equipment");
        equipmentCol.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getEquipmentId()));
        equipmentCol.setPrefWidth(75);

        TableColumn<LogEntry, String> outcomeCol = new TableColumn<>("Result");
        outcomeCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getOutcome().name()));
        outcomeCol.setPrefWidth(75);
        outcomeCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String outcome, boolean empty) {
                super.updateItem(outcome, empty);
                if (empty || outcome == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(outcome);
                    setStyle(LogEntry.Outcome.WON.name().equals(outcome)
                            ? "-fx-text-fill: #1b7f3b; -fx-font-weight: bold;"
                            : "-fx-text-fill: #b00020; -fx-font-weight: bold;");
                }
            }
        });

        TableColumn<LogEntry, String> detailsCol = new TableColumn<>("Details");
        detailsCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getDetails()));
        detailsCol.setMinWidth(220);
        // Details takes the rest of the panel width, so the version numbers are visible without scrolling
        detailsCol.prefWidthProperty().bind(table.widthProperty()
                .subtract(timeCol.widthProperty()).subtract(clientCol.widthProperty())
                .subtract(equipmentCol.widthProperty()).subtract(outcomeCol.widthProperty()).subtract(18));

        table.getColumns().setAll(List.of(timeCol, clientCol, equipmentCol, outcomeCol, detailsCol));
        table.setPlaceholder(new Label("No update attempts yet"));

        Label title = new Label("Event log (Race Condition)");
        title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        VBox root = new VBox(8, title, countLabel, table);
        VBox.setVgrow(table, Priority.ALWAYS);
        root.setPadding(new Insets(10));
        return root;
    }

    /** Newest entry on top. Called on an OCSF client thread, so the UI change runs on the JavaFX thread. */
    @Override
    public void eventLogged(LogEntry entry) {
        Platform.runLater(() -> {
            table.getItems().add(0, entry);
            if (entry.getOutcome() == LogEntry.Outcome.WON) {
                won++;
            } else {
                blocked++;
            }
            countLabel.setText("Won: " + won + "   Blocked: " + blocked);
        });
    }
}
