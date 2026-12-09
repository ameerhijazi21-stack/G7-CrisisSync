package server.control;

import ocsf.server.ConnectionToClient;

import java.net.InetAddress;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * OWNER: Mohamed.
 * Keeps track of connected clients and tells the monitor screen.
 */
public class ConnectionTracker {

    /** IP + host name of every connected client, read while the socket is still open. */
    private final Map<ConnectionToClient, ClientInfo> connected = new ConcurrentHashMap<>();

    /** Called by CrisisSyncServer when a client connects. */
    public void clientConnected(ConnectionToClient client) {
        InetAddress address = client.getInetAddress();
        String ip = address == null ? "unknown" : address.getHostAddress();
        String hostName = address == null ? "unknown" : address.getHostName();

        ClientInfo info = new ClientInfo(ip, hostName, ClientInfo.ConnectionStatus.CONNECTED);
        connected.put(client, info);
        System.out.println("[CONNECT] " + hostName + " (" + ip + ")");
        ServerEvents.fireClientStatusChanged(info);
    }

    /**
     * Called by CrisisSyncServer when a client disconnects or its connection fails.
     * The socket is already closed, so the IP comes from the map, not from getInetAddress().
     * OCSF may call this twice for one client; only the first call is reported.
     */
    public void clientDisconnected(ConnectionToClient client) {
        ClientInfo known = connected.remove(client);
        if (known == null) {
            return;
        }
        ClientInfo info = new ClientInfo(known.getIp(), known.getHostName(),
                ClientInfo.ConnectionStatus.DISCONNECTED);
        System.out.println("[DISCONNECT] " + known.getHostName() + " (" + known.getIp() + ")");
        ServerEvents.fireClientStatusChanged(info);
    }

    /** Number of clients connected right now. */
    public int getConnectedCount() {
        return connected.size();
    }
}
