package server.control;

/**
 * Observer interface: server screens implement it, controllers fire it.
 * This keeps control from importing boundary (Package Diagram rule 5).
 * Events arrive on an OCSF thread - wrap UI changes in Platform.runLater(...).
 */
public interface ServerEventListener {

    /** Fired by ConnectionTracker (Mohamed) when a client connects or disconnects. */
    default void clientStatusChanged(ClientInfo client) { }

    /** Fired by EventLog (Ayham) when a reservation is won or blocked. */
    default void eventLogged(LogEntry entry) { }

    /** Fired by EquipmentQueryController (Mohamed) after a READ (SELECT) for a client. */
    default void queryLogged(String description) { }
}
