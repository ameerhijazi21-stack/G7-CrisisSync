package server.control;

/**
 * OWNER: Ayham.
 * Server event log: who won and who was blocked on each update attempt.
 */
public class EventLog {

    public static void logWon(String clientIp, int equipmentId, String details) {
        // TODO (Ayham): ServerEvents.fireEventLogged(new LogEntry(LocalDateTime.now(), clientIp, equipmentId, LogEntry.Outcome.WON, details));
    }

    public static void logBlocked(String clientIp, int equipmentId, String details) {
        // TODO (Ayham): same with LogEntry.Outcome.BLOCKED
    }
}
