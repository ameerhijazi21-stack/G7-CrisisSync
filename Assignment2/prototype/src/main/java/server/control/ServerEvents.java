package server.control;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Shared hub that delivers server events to every registered screen. Thread-safe. */
public final class ServerEvents {

    private static final List<ServerEventListener> LISTENERS = new CopyOnWriteArrayList<>();

    private ServerEvents() { }

    public static void addListener(ServerEventListener listener) {
        LISTENERS.add(listener);
    }

    public static void fireClientStatusChanged(ClientInfo client) {
        for (ServerEventListener l : LISTENERS) {
            l.clientStatusChanged(client);
        }
    }

    public static void fireQueryLogged(String description) {
        for (ServerEventListener l : LISTENERS) {
            l.queryLogged(description);
        }
    }

    public static void fireEventLogged(LogEntry entry) {
        for (ServerEventListener l : LISTENERS) {
            l.eventLogged(entry);
        }
    }
}
