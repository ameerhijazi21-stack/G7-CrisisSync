package common.protocol;

import common.entity.Equipment;

import java.io.Serializable;

/** Result of a status update. equipment = the row after the update (SUCCESS) or the current row (CONFLICT, may be null). */
public class UpdateResult implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Status { SUCCESS, CONFLICT }

    private final Status status;
    private final Equipment equipment;
    private final String message;

    public UpdateResult(Status status, Equipment equipment, String message) {
        this.status = status;
        this.equipment = equipment;
        this.message = message;
    }

    public static UpdateResult success(Equipment updated) {
        return new UpdateResult(Status.SUCCESS, updated, "Equipment " + updated.getEquipmentId() + " updated");
    }

    /** Another client changed the equipment first (its version is newer than the one this client saw). */
    public static UpdateResult conflict(int equipmentId, Equipment current) {
        return new UpdateResult(Status.CONFLICT, current,
                "Conflict: equipment " + equipmentId + " was changed by another client");
    }

    /** The version is current, but the equipment is not Available, so it cannot be changed. */
    public static UpdateResult notAvailable(int equipmentId, Equipment current) {
        return new UpdateResult(Status.CONFLICT, current,
                "Equipment " + equipmentId + " is " + current.getStatus()
                        + " - only Available equipment can be changed");
    }

    /** No equipment with this id. */
    public static UpdateResult notFound(int equipmentId) {
        return new UpdateResult(Status.CONFLICT, null, "Equipment " + equipmentId + " does not exist");
    }

    public Status getStatus() { return status; }
    public Equipment getEquipment() { return equipment; }
    public String getMessage() { return message; }
    public boolean isSuccess() { return status == Status.SUCCESS; }
}
