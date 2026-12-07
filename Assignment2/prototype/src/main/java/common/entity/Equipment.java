package common.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

/** One row of the Equipment table. Shared by client and server (sent over OCSF). */
public class Equipment implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int equipmentId;
    private final String equipmentType;
    private final EquipmentStatus status;
    private final int currentStationId;
    private final int engineHours;
    private final LocalDateTime lastStatusUpdate;
    private final int version;

    public Equipment(int equipmentId, String equipmentType, EquipmentStatus status,
                     int currentStationId, int engineHours,
                     LocalDateTime lastStatusUpdate, int version) {
        this.equipmentId = equipmentId;
        this.equipmentType = equipmentType;
        this.status = status;
        this.currentStationId = currentStationId;
        this.engineHours = engineHours;
        this.lastStatusUpdate = lastStatusUpdate;
        this.version = version;
    }

    public int getEquipmentId() { return equipmentId; }
    public String getEquipmentType() { return equipmentType; }
    public EquipmentStatus getStatus() { return status; }
    public int getCurrentStationId() { return currentStationId; }
    public int getEngineHours() { return engineHours; }
    public LocalDateTime getLastStatusUpdate() { return lastStatusUpdate; }
    public int getVersion() { return version; }

    @Override
    public String toString() {
        return equipmentId + " " + equipmentType + " [" + status + ", station " + currentStationId + ", v" + version + "]";
    }
}
