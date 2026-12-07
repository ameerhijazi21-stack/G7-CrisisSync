package client.boundary;

import client.control.ClientContext;
import client.control.EquipmentRow;
import client.control.StatusUpdateView;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * OWNER: Ameer.
 * Panel under the table: status ComboBox, station TextField, Save button,
 * green success message and conflict Alert.
 */
public class StatusUpdatePanel implements StatusUpdateView {

    private static final String GREEN = "-fx-text-fill: #1b7f3b; -fx-font-weight: bold;";
    private static final String RED = "-fx-text-fill: #b00020;";

    private final ClientContext context;
    private EquipmentRow selectedRow;

    private final Label selectedLabel = new Label("No equipment selected");
    private final ComboBox<String> statusBox = new ComboBox<>();
    private final TextField stationField = new TextField();
    private final Button saveButton = new Button("Save");
    private final Label messageLabel = new Label();

    public StatusUpdatePanel(ClientContext context) {
        this.context = context;
        context.setStatusUpdateView(this);
    }

    public Parent createView() {
        statusBox.getItems().setAll(context.getStatusUpdateController().getStatusOptions());
        statusBox.setPromptText("Status");
        stationField.setPromptText("Station ID");
        stationField.setPrefColumnCount(6);
        saveButton.setDisable(true);
        saveButton.setOnAction(e -> onSave());

        HBox controls = new HBox(10, new Label("New status:"), statusBox,
                new Label("Station:"), stationField, saveButton);
        VBox root = new VBox(8, selectedLabel, controls, messageLabel);
        root.setPadding(new Insets(10));
        return root;
    }

    /** Called by the table screen when the user selects a row (null = nothing selected). */
    public void setSelectedRow(EquipmentRow row) {
        this.selectedRow = row;
        if (row == null) {
            selectedLabel.setText("No equipment selected");
            saveButton.setDisable(true);
            return;
        }
        selectedLabel.setText("Selected: " + row.getEquipmentId() + " " + row.getEquipmentType()
                + " (version " + row.getVersion() + ")");
        statusBox.setValue(row.getStatus());
        stationField.setText(String.valueOf(row.getCurrentStationId()));
        saveButton.setDisable(false);
        messageLabel.setText("");
    }

    private void onSave() {
        if (selectedRow == null) {
            showError("Select equipment in the table first");
            return;
        }
        String status = statusBox.getValue();
        if (status == null) {
            showError("Choose a status");
            return;
        }
        int station;
        try {
            station = Integer.parseInt(stationField.getText().trim());
            if (station <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            showError("Station ID must be a positive number");
            return;
        }
        messageLabel.setText("");
        context.getStatusUpdateController().requestUpdate(
                selectedRow.getEquipmentId(), status, station, selectedRow.getVersion());
    }

    private void showError(String text) {
        messageLabel.setStyle(RED);
        messageLabel.setText(text);
    }

    @Override
    public void showSuccess(String message) {
        Platform.runLater(() -> {
            messageLabel.setStyle(GREEN);
            messageLabel.setText(message);
        });
    }

    @Override
    public void rowUpdated(EquipmentRow row) {
        Platform.runLater(() -> {
            if (selectedRow != null && selectedRow.getEquipmentId() == row.getEquipmentId()) {
                String keepMessage = messageLabel.getText();
                String keepStyle = messageLabel.getStyle();
                setSelectedRow(row);
                messageLabel.setStyle(keepStyle);
                messageLabel.setText(keepMessage);
            }
        });
    }

    @Override
    public void showConflict(String message) {
        Platform.runLater(() -> {
            messageLabel.setText("");
            Alert alert = new Alert(Alert.AlertType.WARNING, message);
            alert.setHeaderText("Update blocked");
            alert.show();
        });
    }
}
