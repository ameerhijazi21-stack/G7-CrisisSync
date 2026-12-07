package client.control;

/**
 * Display row for the JavaFX table. Controllers convert Equipment -> EquipmentRow,
 * so client.boundary never imports common.entity (Package Diagram rule 2).
 */
public class EquipmentRow {

    private final int equipmentId;
    private final String equipmentType;
    private final String status;
    private final int currentStationId;
    private final int engineHours;
    private final String lastStatusUpdate;
    private final int version;

    public EquipmentRow(int equipmentId, String equipmentType, String status, int currentStationId,
                        int engineHours, String lastStatusUpdate, int version) {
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
    public String getStatus() { return status; }
    public int getCurrentStationId() { return currentStationId; }
    public int getEngineHours() { return engineHours; }
    public String getLastStatusUpdate() { return lastStatusUpdate; }
    public int getVersion() { return version; }
}
