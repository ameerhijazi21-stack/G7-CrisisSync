package server;

/**
 * OWNER: Ayham.
 * Manual check (not run by Maven): 3 threads try to update equipment 101 at the same moment
 * with the same expected version. Exactly ONE must succeed.
 *
 * Run from IntelliJ with VM option -Ddb.password=YOUR_PASSWORD after running db/crisissync_proto.sql.
 */
public class RaceConditionCheck {

    public static void main(String[] args) throws Exception {
        // TODO (Ayham):
        //  1. read the current version of 101 (EquipmentUpdateDAO.findById(101))
        //  2. CountDownLatch start = new CountDownLatch(1);
        //     3 threads: start.await(); rows = new EquipmentUpdateDAO().updateStatusOptimistic(
        //                   new StatusUpdateRequest(101, EquipmentStatus.RESERVED, 2, version));
        //  3. start.countDown(); join all; count rows == 1
        //  4. print "PASS" if exactly one succeeded, otherwise "FAIL"
    }
}
