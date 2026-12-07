package server.control;

import ocsf.server.ConnectionToClient;

/**
 * OWNER: Mohamed.
 * Keeps track of connected clients and tells the monitor screen.
 */
public class ConnectionTracker {

    /** Called by CrisisSyncServer when a client connects. */
    public void clientConnected(ConnectionToClient client) {
        // TODO (Mohamed): read IP + host name from client.getInetAddress(),
        //  remember the client, then call ServerEvents.fireClientStatusChanged(new ClientInfo(..., CONNECTED)).
    }

    /** Called by CrisisSyncServer when a client disconnects or its connection fails. */
    public void clientDisconnected(ConnectionToClient client) {
        // TODO (Mohamed): find the remembered client (getInetAddress() may be null after disconnect),
        //  then call ServerEvents.fireClientStatusChanged(new ClientInfo(..., DISCONNECTED)).
    }
}
