package server.boundary;

import javafx.application.Platform;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import server.control.ClientInfo;
import server.control.ServerEventListener;
import server.control.ServerEvents;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * OWNER: Mohamed.
 * Server monitor: table of clients with IP, Host Name and CONNECTED / DISCONNECTED,
 * plus a short activity list (connects, disconnects and READ queries).
 */
public class ServerMonitorScreen implements ServerEventListener {

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final TableView<ClientInfo> clientTable = new TableView<>();
    private final ListView<String> activityList = new ListView<>();
    private final Label countLabel = new Label("Connected clients: 0");

    public ServerMonitorScreen() {
        ServerEvents.addListener(this);
    }

    /** Built once by ServerMain and placed on the left side of the server window. */
    public Parent createView() {
        TableColumn<ClientInfo, String> ipCol = new TableColumn<>("IP");
        ipCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getIp()));
        ipCol.setPrefWidth(130);

        TableColumn<ClientInfo, String> hostCol = new TableColumn<>("Host Name");
        hostCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getHostName()));
        hostCol.setPrefWidth(170);

        TableColumn<ClientInfo, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getStatus().name()));
        statusCol.setPrefWidth(130);
        statusCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(status);
                    setStyle(ClientInfo.ConnectionStatus.CONNECTED.name().equals(status)
                            ? "-fx-text-fill: #1b7f3b; -fx-font-weight: bold;"
                            : "-fx-text-fill: #b00020; -fx-font-weight: bold;");
                }
            }
        });

        clientTable.getColumns().setAll(java.util.List.of(ipCol, hostCol, statusCol));
        clientTable.setPlaceholder(new Label("No clients yet - waiting for connections"));
        activityList.setPrefHeight(150);

        Label title = new Label("Connected clients");
        title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        VBox root = new VBox(8, title, countLabel, clientTable, new Label("Activity"), activityList);
        VBox.setVgrow(clientTable, Priority.ALWAYS);
        root.setPadding(new Insets(10));
        return root;
    }

    /** Adds a new row, or replaces the row of the same client (same IP + host name). */
    @Override
    public void clientStatusChanged(ClientInfo client) {
        Platform.runLater(() -> {
            boolean replaced = false;
            for (int i = 0; i < clientTable.getItems().size(); i++) {
                ClientInfo row = clientTable.getItems().get(i);
                if (sameClient(row, client)) {
                    clientTable.getItems().set(i, client);
                    replaced = true;
                    break;
                }
            }
            if (!replaced) {
                clientTable.getItems().add(client);
            }
            long connected = clientTable.getItems().stream()
                    .filter(c -> c.getStatus() == ClientInfo.ConnectionStatus.CONNECTED).count();
            countLabel.setText("Connected clients: " + connected);
            addActivity(client.getStatus() + "  " + client.getHostName() + " (" + client.getIp() + ")");
        });
    }

    @Override
    public void queryLogged(String description) {
        Platform.runLater(() -> addActivity(description));
    }

    /**
     * Same computer = same IP and host name. A reconnecting client takes its old row back;
     * if one computer runs two clients, the first DISCONNECTED row is reused.
     */
    private boolean sameClient(ClientInfo row, ClientInfo client) {
        if (!row.getIp().equals(client.getIp()) || !row.getHostName().equals(client.getHostName())) {
            return false;
        }
        // connecting: reuse a DISCONNECTED row of this computer; disconnecting: mark a CONNECTED one
        return row.getStatus() != client.getStatus();
    }

    private void addActivity(String text) {
        activityList.getItems().add(0, LocalTime.now().format(TIME) + "  " + text);
    }
}
