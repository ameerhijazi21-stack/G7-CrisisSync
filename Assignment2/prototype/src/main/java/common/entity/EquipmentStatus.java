package common.entity;

/** Equipment status values, exactly as stored in the Equipment.status column. */
public enum EquipmentStatus {
    AVAILABLE("Available"),
    RESERVED("Reserved"),
    OUT_OF_SERVICE("OutOfService");

    private final String dbValue;

    EquipmentStatus(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    public static EquipmentStatus fromDbValue(String value) {
        for (EquipmentStatus s : values()) {
            if (s.dbValue.equalsIgnoreCase(value)) {
                return s;
            }
        }
        throw new IllegalArgumentException("Unknown equipment status: " + value);
    }

    @Override
    public String toString() {
        return dbValue;
    }
}
