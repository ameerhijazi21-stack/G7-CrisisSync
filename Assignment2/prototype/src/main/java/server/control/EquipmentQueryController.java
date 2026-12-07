package server.control;

import common.entity.Equipment;

import java.util.ArrayList;
import java.util.List;

/**
 * OWNER: Mohamed.
 * Read side: returns all equipment for the client table.
 */
public class EquipmentQueryController {

    public List<Equipment> getAllEquipment() {
        // TODO (Mohamed): return new EquipmentDAO().findAll();
        return new ArrayList<>();
    }
}
