package client.control;

import common.entity.Equipment;
import common.entity.EquipmentStatus;
import common.protocol.Message;
import common.protocol.MessageType;
import common.protocol.StatusUpdateRequest;
import common.protocol.UpdateResult;

import java.util.ArrayList;
import java.util.List;

/**
 * OWNER: Ameer.
 * Write side on the client: sends status updates and applies live updates from the server.
 */
public class StatusUpdateClientController {

    private final ClientContext context;

    public StatusUpdateClientController(ClientContext context) {
        this.context = context;
    }

    /** Values for the status ComboBox: Available, Reserved, OutOfService. */
    public List<String> getStatusOptions() {
        List<String> options = new ArrayList<>();
        for (EquipmentStatus s : EquipmentStatus.values()) {
            options.add(s.getDbValue());
        }
        return options;
    }

    /**
     * Called by the update panel when the user clicks Save.
     * expectedVersion = the version shown in the selected table row (optimistic locking).
     */
    public void requestUpdate(int equipmentId, String newStatus, int newStationId, int expectedVersion) {
        StatusUpdateRequest request = new StatusUpdateRequest(
                equipmentId, EquipmentStatus.fromDbValue(newStatus), newStationId, expectedVersion);
        context.getClient().send(new Message(MessageType.UPDATE_STATUS, request));
    }

    /** Called by CrisisSyncClient on UPDATE_SUCCESS / UPDATE_CONFLICT (only this client gets it). */
    public void handleUpdateResult(UpdateResult result) {
        StatusUpdateView view = context.getStatusUpdateView();
        if (view == null || result == null) {
            return;
        }
        if (result.isSuccess()) {
            view.showSuccess(result.getMessage());
        } else {
            view.showConflict(result.getMessage());
            // The row this client saw is out of date: show the current one so the user can retry.
            if (result.getEquipment() != null) {
                applyRow(EquipmentClientController.toRow(result.getEquipment()));
            }
        }
    }

    /** Called by CrisisSyncClient on EQUIPMENT_UPDATED (every connected client gets it). */
    public void handleEquipmentUpdated(Equipment updated) {
        if (updated != null) {
            applyRow(EquipmentClientController.toRow(updated));
        }
    }

    /** Updates the table row and lets the panel refresh the selected row's version. */
    private void applyRow(EquipmentRow row) {
        EquipmentView table = context.getEquipmentView();
        if (table != null) {
            table.updateRow(row);
        }
        StatusUpdateView panel = context.getStatusUpdateView();
        if (panel != null) {
            panel.rowUpdated(row);
        }
    }
}
