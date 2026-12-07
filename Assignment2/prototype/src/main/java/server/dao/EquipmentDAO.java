package server.dao;

import common.entity.Equipment;

import java.util.ArrayList;
import java.util.List;

/**
 * OWNER: Mohamed.
 * Read queries on the Equipment table (PreparedStatement only).
 */
public class EquipmentDAO {

    public List<Equipment> findAll() {
        // TODO (Mohamed): SELECT * FROM Equipment ORDER BY equipment_id
        //  map each row to new Equipment(...) with EquipmentStatus.fromDbValue(rs.getString("status"))
        return new ArrayList<>();
    }
}
