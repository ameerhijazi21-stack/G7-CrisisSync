package client.boundary;

import client.control.ClientContext;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * OWNER: Mohamed.
 * First client screen: server IP + port (no hard-coded localhost) and a Connect button.
 */
public class ConnectScreen {

    private static final String DEFAULT_PORT = "5555";

    private final Stage stage;

    private final TextField ipField = new TextField();
    private final TextField portField = new TextField(DEFAULT_PORT);
    private final Button connectButton = new Button("Connect");
    private final Label errorLabel = new Label();

    public ConnectScreen(Stage stage) {
        this.stage = stage;
    }

    public Parent createView() {
        Label title = new Label("Connect to CrisisSync server");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        ipField.setPromptText("Server IP, e.g. 192.168.1.20");
        portField.setPromptText("Port");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.addRow(0, new Label("Server IP:"), ipField);
        form.addRow(1, new Label("Port:"), portField);

        errorLabel.setStyle("-fx-text-fill: #b00020;");
        errorLabel.setWrapText(true);

        connectButton.setDefaultButton(true);   // Enter = Connect
        connectButton.setOnAction(e -> onConnect());

        VBox root = new VBox(14, title, form, connectButton, errorLabel);
        root.setAlignment(Pos.CENTER_LEFT);
        root.setPadding(new Insets(20));
        return root;
    }

    /** Validates the fields, then connects on a background thread so the window does not freeze. */
    private void onConnect() {
        String ip = ipField.getText().trim();
        if (ip.isEmpty()) {
            showError("Enter the server IP address");
            return;
        }
        int port;
        try {
            port = Integer.parseInt(portField.getText().trim());
            if (port < 1 || port > 65535) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            showError("Port must be a number between 1 and 65535");
            return;
        }

        errorLabel.setText("Connecting to " + ip + ":" + port + " ...");
        errorLabel.setStyle("-fx-text-fill: #555555;");
        connectButton.setDisable(true);

        Thread connectThread = new Thread(() -> {
            try {
                ClientContext context = ClientContext.connect(ip, port);
                Platform.runLater(() -> openTable(context, ip, port));
            } catch (IOException ex) {
                Platform.runLater(() -> {
                    showError("Cannot connect to " + ip + ":" + port + " - " + ex.getMessage());
                    connectButton.setDisable(false);
                });
            }
        }, "connect");
        connectThread.setDaemon(true);
        connectThread.start();
    }

    private void openTable(ClientContext context, String ip, int port) {
        EquipmentTableScreen table = new EquipmentTableScreen(context);
        stage.setTitle("CrisisSync Client - connected to " + ip + ":" + port);
        stage.setScene(new Scene(table.createView(), 900, 600));
        stage.setOnCloseRequest(e -> context.disconnect());   // clean disconnect -> server shows DISCONNECTED
    }

    private void showError(String message) {
        errorLabel.setStyle("-fx-text-fill: #b00020;");
        errorLabel.setText(message);
    }
}
