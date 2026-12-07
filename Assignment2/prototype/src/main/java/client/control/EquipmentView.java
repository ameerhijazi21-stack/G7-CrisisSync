package client.control;

import java.util.List;

/**
 * Observer interface implemented by the equipment table screen (Mohamed).
 * Calls arrive on the OCSF thread - wrap UI changes in Platform.runLater(...).
 */
public interface EquipmentView {

    /** Replace the whole table (answer to GET_EQUIPMENT_LIST). Called by EquipmentClientController. */
    void showEquipmentList(List<EquipmentRow> rows);

    /** Replace one row (live sync, EQUIPMENT_UPDATED). Called by StatusUpdateClientController. */
    void updateRow(EquipmentRow row);

    /** Show an error to the user. */
    void showError(String message);
}
