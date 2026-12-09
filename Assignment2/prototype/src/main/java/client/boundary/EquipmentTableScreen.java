package client.boundary;

import client.control.ClientContext;
import client.control.EquipmentRow;
import client.control.EquipmentView;
import javafx.application.Platform;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

import java.util.List;

/**
 * OWNER: Mohamed.
 * Main client screen: live TableView of all equipment + Ameer's StatusUpdatePanel at the bottom.
 */
public class EquipmentTableScreen implements EquipmentView {

    private final ClientContext context;
    private final StatusUpdatePanel updatePanel;
    private final TableView<EquipmentRow> table = new TableView<>();

    public EquipmentTableScreen(ClientContext context) {
        this.context = context;
        this.updatePanel = new StatusUpdatePanel(context);   // Ameer's panel
        context.setEquipmentView(this);
    }

    public Parent createView() {
        table.getColumns().setAll(List.of(
                intColumn("ID", 60, EquipmentRow::getEquipmentId),
                textColumn("Type", 170, EquipmentRow::getEquipmentType),
                textColumn("Status", 120, EquipmentRow::getStatus),
                intColumn("Station", 80, EquipmentRow::getCurrentStationId),
                intColumn("Engine Hours", 110, EquipmentRow::getEngineHours),
                textColumn("Last Update", 190, EquipmentRow::getLastStatusUpdate),
                intColumn("Version", 70, EquipmentRow::getVersion)));
        table.setPlaceholder(new Label("Loading equipment from the server..."));
        table.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldRow, newRow) -> updatePanel.setSelectedRow(newRow));

        Button refreshButton = new Button("Refresh");
        refreshButton.setOnAction(e -> context.getEquipmentController().requestEquipmentList());
        Label title = new Label("Equipment");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        HBox header = new HBox(12, title, refreshButton);
        header.setPadding(new Insets(10, 10, 0, 10));

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(table);
        root.setBottom(updatePanel.createView());
        BorderPane.setMargin(table, new Insets(10));

        context.getEquipmentController().requestEquipmentList();
        return root;
    }

    @Override
    public void showEquipmentList(List<EquipmentRow> rows) {
        Platform.runLater(() -> {
            Integer selectedId = selectedId();
            table.getItems().setAll(rows);
            table.setPlaceholder(new Label("No equipment in the database"));
            reselect(selectedId);
        });
    }

    /** Live sync: replace the row with the same equipment id (add it if it is new). */
    @Override
    public void updateRow(EquipmentRow row) {
        Platform.runLater(() -> {
            Integer selectedId = selectedId();
            List<EquipmentRow> items = table.getItems();
            for (int i = 0; i < items.size(); i++) {
                if (items.get(i).getEquipmentId() == row.getEquipmentId()) {
                    items.set(i, row);
                    reselect(selectedId);
                    return;
                }
            }
            items.add(row);
        });
    }

    @Override
    public void showError(String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR, message);
            alert.setHeaderText("CrisisSync");
            alert.show();
        });
    }

    private Integer selectedId() {
        EquipmentRow selected = table.getSelectionModel().getSelectedItem();
        return selected == null ? null : selected.getEquipmentId();
    }

    /** Keeps the user's selection after the table content changes. */
    private void reselect(Integer equipmentId) {
        if (equipmentId == null) {
            return;
        }
        for (EquipmentRow r : table.getItems()) {
            if (r.getEquipmentId() == equipmentId) {
                table.getSelectionModel().select(r);
                return;
            }
        }
    }

    private static TableColumn<EquipmentRow, String> textColumn(
            String title, double width, java.util.function.Function<EquipmentRow, String> getter) {
        TableColumn<EquipmentRow, String> col = new TableColumn<>(title);
        col.setCellValueFactory(c -> new ReadOnlyStringWrapper(getter.apply(c.getValue())));
        col.setPrefWidth(width);
        return col;
    }

    private static TableColumn<EquipmentRow, Integer> intColumn(
            String title, double width, java.util.function.Function<EquipmentRow, Integer> getter) {
        TableColumn<EquipmentRow, Integer> col = new TableColumn<>(title);
        col.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(getter.apply(c.getValue())));
        col.setPrefWidth(width);
        return col;
    }
}
