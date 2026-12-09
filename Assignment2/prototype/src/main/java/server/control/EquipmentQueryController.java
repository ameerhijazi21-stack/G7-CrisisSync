package server.control;

import common.entity.Equipment;
import server.dao.EquipmentDAO;

import java.util.List;

/**
 * OWNER: Mohamed.
 * Read side: returns all equipment for the client table.
 */
public class EquipmentQueryController {

    private final EquipmentDAO equipmentDAO = new EquipmentDAO();

    /** Answer to GET_EQUIPMENT_LIST. The SELECT is written to the server event log (defense step 2). */
    public List<Equipment> getAllEquipment() {
        List<Equipment> list = equipmentDAO.findAll();
        String description = "READ  SELECT * FROM Equipment ORDER BY equipment_id -> " + list.size() + " rows";
        System.out.println("[" + description + "]");
        ServerEvents.fireQueryLogged(description);
        return list;
    }
}
