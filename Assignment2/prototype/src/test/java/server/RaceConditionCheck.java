package server;

import common.entity.Equipment;
import common.entity.EquipmentStatus;
import common.protocol.StatusUpdateRequest;
import server.dao.EquipmentUpdateDAO;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * OWNER: Ayham.
 * Manual check (not run by Maven): 3 threads try to update equipment 101 at the same moment
 * with the same expected version. Exactly ONE must succeed.
 *
 * Run from IntelliJ with VM option -Ddb.password=YOUR_PASSWORD after running db/crisissync_proto.sql.
 * The check changes row 101 (status, station and version). To reset it in MySQL Workbench:
 *   UPDATE Equipment SET status = 'Available', current_station_id = 1, version = 1 WHERE equipment_id = 101;
 */
public class RaceConditionCheck {

    private static final int EQUIPMENT_ID = 101;
    private static final int THREADS = 3;

    public static void main(String[] args) throws Exception {
        EquipmentUpdateDAO dao = new EquipmentUpdateDAO();

        // 1. the version all three "clients" saw in their table
        Equipment before = dao.findById(EQUIPMENT_ID);
        if (before == null) {
            System.out.println("FAIL - equipment " + EQUIPMENT_ID + " not found. Run db/crisissync_proto.sql first.");
            return;
        }
        if (before.getStatus() != EquipmentStatus.AVAILABLE) {
            System.out.println("Equipment " + EQUIPMENT_ID + " is " + before.getStatus()
                    + " - only Available equipment can be updated. Reset it first (see the comment at the top).");
            return;
        }
        int version = before.getVersion();
        System.out.println("Equipment " + EQUIPMENT_ID + " before: status " + before.getStatus()
                + ", version " + version);

        // 2. three threads wait at the same gate, then update together
        CountDownLatch start = new CountDownLatch(1);
        AtomicInteger winners = new AtomicInteger();
        Thread[] threads = new Thread[THREADS];
        for (int i = 0; i < THREADS; i++) {
            int clientNo = i + 1;
            threads[i] = new Thread(() -> {
                try {
                    start.await();
                    int rows = new EquipmentUpdateDAO().updateStatusOptimistic(
                            new StatusUpdateRequest(EQUIPMENT_ID, EquipmentStatus.RESERVED, clientNo, version));
                    System.out.println("Client " + clientNo + ": " + (rows == 1 ? "WON" : "BLOCKED"));
                    if (rows == 1) {
                        winners.incrementAndGet();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "client-" + clientNo);
            threads[i].start();
        }

        // 3. open the gate and wait for all
        start.countDown();
        for (Thread t : threads) {
            t.join();
        }

        // 4. exactly one winner, and the version went up by exactly one
        Equipment after = dao.findById(EQUIPMENT_ID);
        System.out.println("Equipment " + EQUIPMENT_ID + " after: status " + after.getStatus()
                + ", station " + after.getCurrentStationId() + ", version " + after.getVersion());
        boolean pass = winners.get() == 1 && after.getVersion() == version + 1;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + winners.get() + " of " + THREADS
                + " updates succeeded (expected exactly 1)");
    }
}
