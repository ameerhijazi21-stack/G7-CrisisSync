package server.control;

import java.time.LocalDateTime;

/**
 * OWNER: Ayham.
 * Server event log: who won and who was blocked on each update attempt.
 * Each entry is printed to the console and shown on the server screen (EventLogPanel).
 */
public class EventLog {

    public static void logWon(String clientIp, int equipmentId, String details) {
        log(new LogEntry(LocalDateTime.now(), clientIp, equipmentId, LogEntry.Outcome.WON, details));
    }

    public static void logBlocked(String clientIp, int equipmentId, String details) {
        log(new LogEntry(LocalDateTime.now(), clientIp, equipmentId, LogEntry.Outcome.BLOCKED, details));
    }

    private static void log(LogEntry entry) {
        System.out.println("[EVENT] " + entry);
        ServerEvents.fireEventLogged(entry);
    }
}
