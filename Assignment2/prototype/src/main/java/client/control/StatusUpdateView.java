package client.control;

/**
 * Observer interface implemented by the status update panel (Ameer).
 * Calls arrive on the OCSF thread - wrap UI changes in Platform.runLater(...).
 */
public interface StatusUpdateView {

    /** Green success message. */
    void showSuccess(String message);

    /** Alert: another client won the race. */
    void showConflict(String message);

    /** A row changed on the server (any client). Lets the panel refresh the selected row's version. */
    default void rowUpdated(EquipmentRow row) { }
}
