package server.control;

import java.time.LocalDateTime;

/** One line of the server event log: who won or who was blocked on which equipment. */
public class LogEntry {

    public enum Outcome { WON, BLOCKED }

    private final LocalDateTime time;
    private final String clientIp;
    private final int equipmentId;
    private final Outcome outcome;
    private final String details;

    public LogEntry(LocalDateTime time, String clientIp, int equipmentId, Outcome outcome, String details) {
        this.time = time;
        this.clientIp = clientIp;
        this.equipmentId = equipmentId;
        this.outcome = outcome;
        this.details = details;
    }

    public LocalDateTime getTime() { return time; }
    public String getClientIp() { return clientIp; }
    public int getEquipmentId() { return equipmentId; }
    public Outcome getOutcome() { return outcome; }
    public String getDetails() { return details; }

    @Override
    public String toString() {
        return time + "  " + clientIp + "  equipment " + equipmentId + "  " + outcome + "  " + details;
    }
}
