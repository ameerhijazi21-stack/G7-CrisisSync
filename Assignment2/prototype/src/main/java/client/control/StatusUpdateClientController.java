package client.control;

import common.entity.Equipment;
import common.entity.EquipmentStatus;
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
     * expectedVersion = the version shown in the selected table row.
     */
    public void requestUpdate(int equipmentId, String newStatus, int newStationId, int expectedVersion) {
        // TODO (Ameer): build new StatusUpdateRequest(equipmentId, EquipmentStatus.fromDbValue(newStatus), newStationId, expectedVersion)
        //  and context.getClient().send(new Message(MessageType.UPDATE_STATUS, request));
    }

    /** Called by CrisisSyncClient on UPDATE_SUCCESS / UPDATE_CONFLICT (only this client gets it). */
    public void handleUpdateResult(UpdateResult result) {
        // TODO (Ameer): success -> context.getStatusUpdateView().showSuccess(result.getMessage())
        //  conflict -> context.getStatusUpdateView().showConflict(result.getMessage())
    }

    /** Called by CrisisSyncClient on EQUIPMENT_UPDATED (every client gets it). */
    public void handleEquipmentUpdated(Equipment updated) {
        // TODO (Ameer): context.getEquipmentView().updateRow(EquipmentClientController.toRow(updated));
    }
}
