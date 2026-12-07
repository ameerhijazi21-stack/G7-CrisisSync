package client.control;

import common.entity.Equipment;

import java.util.List;

/**
 * OWNER: Mohamed.
 * Read side on the client: asks for the equipment list and fills the table.
 */
public class EquipmentClientController {

    private final ClientContext context;

    public EquipmentClientController(ClientContext context) {
        this.context = context;
    }

    /** Called by the table screen when it opens (and on a Refresh button). */
    public void requestEquipmentList() {
        // TODO (Mohamed): context.getClient().send(new Message(MessageType.GET_EQUIPMENT_LIST));
    }

    /** Called by CrisisSyncClient on EQUIPMENT_LIST. */
    public void handleEquipmentList(List<Equipment> list) {
        // TODO (Mohamed): convert every Equipment to EquipmentRow (toRow) and call
        //  context.getEquipmentView().showEquipmentList(rows)
    }

    /** Called by CrisisSyncClient on ERROR or when the connection drops. */
    public void handleError(String message) {
        EquipmentView view = context.getEquipmentView();
        if (view != null) {
            view.showError(message);
        } else {
            System.err.println(message);
        }
    }

    /** Equipment -> display row. Public and static so Ameer's controller can reuse it. */
    public static EquipmentRow toRow(Equipment e) {
        return new EquipmentRow(e.getEquipmentId(), e.getEquipmentType(), e.getStatus().getDbValue(),
                e.getCurrentStationId(), e.getEngineHours(),
                e.getLastStatusUpdate() == null ? "" : e.getLastStatusUpdate().toString(), e.getVersion());
    }
}
