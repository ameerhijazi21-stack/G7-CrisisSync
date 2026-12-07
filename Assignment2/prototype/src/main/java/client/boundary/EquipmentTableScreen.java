package client.boundary;

import client.control.ClientContext;
import client.control.EquipmentRow;
import client.control.EquipmentView;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.util.List;

/**
 * OWNER: Mohamed.
 * Main client screen: live TableView of all equipment + Ameer's StatusUpdatePanel at the bottom.
 */
public class EquipmentTableScreen implements EquipmentView {

    private final ClientContext context;
    private final StatusUpdatePanel updatePanel;

    public EquipmentTableScreen(ClientContext context) {
        this.context = context;
        this.updatePanel = new StatusUpdatePanel(context);   // Ameer's panel
        context.setEquipmentView(this);
    }

    public Parent createView() {
        // TODO (Mohamed):
        //  TableView<EquipmentRow> with columns: ID, Type, Status, Station, Engine Hours, Last Update, Version
        //  on row selection -> updatePanel.setSelectedRow(row)
        //  layout: table on top, updatePanel.createView() at the bottom
        //  then context.getEquipmentController().requestEquipmentList();
        return new VBox(new Label("Equipment table (TODO Mohamed)"), updatePanel.createView());
    }

    @Override
    public void showEquipmentList(List<EquipmentRow> rows) {
        // TODO (Mohamed): Platform.runLater(() -> table.getItems().setAll(rows))
    }

    @Override
    public void updateRow(EquipmentRow row) {
        // TODO (Mohamed): Platform.runLater(() -> replace the row with the same equipmentId)
    }

    @Override
    public void showError(String message) {
        // TODO (Mohamed): Platform.runLater(() -> new Alert(Alert.AlertType.ERROR, message).show())
    }
}
