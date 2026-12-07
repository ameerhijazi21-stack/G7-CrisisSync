package common.protocol;

import common.entity.EquipmentStatus;

import java.io.Serializable;

/**
 * Payload of UPDATE_STATUS.
 * expectedVersion = the version the client saw in its table (optimistic locking).
 */
public class StatusUpdateRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int equipmentId;
    private final EquipmentStatus newStatus;
    private final int newStationId;
    private final int expectedVersion;

    public StatusUpdateRequest(int equipmentId, EquipmentStatus newStatus, int newStationId, int expectedVersion) {
        this.equipmentId = equipmentId;
        this.newStatus = newStatus;
        this.newStationId = newStationId;
        this.expectedVersion = expectedVersion;
    }

    public int getEquipmentId() { return equipmentId; }
    public EquipmentStatus getNewStatus() { return newStatus; }
    public int getNewStationId() { return newStationId; }
    public int getExpectedVersion() { return expectedVersion; }
}
