package client.boundary;

import client.control.ClientContext;
import client.control.EquipmentRow;
import client.control.StatusUpdateView;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

/**
 * OWNER: Ameer.
 * Panel under the table: status ComboBox, station TextField, Save button,
 * green success message and conflict Alert.
 */
public class StatusUpdatePanel implements StatusUpdateView {

    private final ClientContext context;
    private EquipmentRow selectedRow;

    public StatusUpdatePanel(ClientContext context) {
        this.context = context;
        context.setStatusUpdateView(this);
    }

    public Parent createView() {
        // TODO (Ameer):
        //  ComboBox<String> with context.getStatusUpdateController().getStatusOptions()
        //  TextField station, Button "Save", Label message
        //  Save -> context.getStatusUpdateController().requestUpdate(
        //              selectedRow.getEquipmentId(), status, station, selectedRow.getVersion())
        return new HBox(new Label("Status update panel (TODO Ameer)"));
    }

    /** Called by the table screen when the user selects a row. */
    public void setSelectedRow(EquipmentRow row) {
        this.selectedRow = row;
    }

    @Override
    public void showSuccess(String message) {
        // TODO (Ameer): Platform.runLater(() -> green label with message)
    }

    @Override
    public void showConflict(String message) {
        // TODO (Ameer): Platform.runLater(() -> new Alert(Alert.AlertType.WARNING, message).show())
    }
}
