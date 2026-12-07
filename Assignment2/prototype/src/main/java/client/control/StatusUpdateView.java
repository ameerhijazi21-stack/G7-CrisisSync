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
}
