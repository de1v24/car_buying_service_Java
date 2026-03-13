package CarDealer.model.user;

import CarDealer.model.enums.UserRole;

public class WarehouseAdmin extends User {
    public WarehouseAdmin(Long id, String name) {
        super(id, name, UserRole.WAREHOUSE_ADMIN);
    }
}
