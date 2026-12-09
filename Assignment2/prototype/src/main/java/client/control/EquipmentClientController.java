package client.control;

import common.entity.Equipment;
import common.protocol.Message;
import common.protocol.MessageType;

import java.util.ArrayList;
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
        context.getClient().send(new Message(MessageType.GET_EQUIPMENT_LIST));
    }

    /** Called by CrisisSyncClient on EQUIPMENT_LIST. */
    public void handleEquipmentList(List<Equipment> list) {
        List<EquipmentRow> rows = new ArrayList<>();
        if (list != null) {
            for (Equipment e : list) {
                rows.add(toRow(e));
            }
        }
        EquipmentView view = context.getEquipmentView();
        if (view != null) {
            view.showEquipmentList(rows);
        }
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
