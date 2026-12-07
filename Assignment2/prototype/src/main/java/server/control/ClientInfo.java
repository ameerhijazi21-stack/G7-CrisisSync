package server.control;

/** One row of the server monitor: a client computer and whether it is connected. */
public class ClientInfo {

    public enum ConnectionStatus { CONNECTED, DISCONNECTED }

    private final String ip;
    private final String hostName;
    private final ConnectionStatus status;

    public ClientInfo(String ip, String hostName, ConnectionStatus status) {
        this.ip = ip;
        this.hostName = hostName;
        this.status = status;
    }

    public String getIp() { return ip; }
    public String getHostName() { return hostName; }
    public ConnectionStatus getStatus() { return status; }
}
