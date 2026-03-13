package CarDealer.model.user;

import CarDealer.model.enums.UserRole;

public class Manager extends User {
    public Manager(Long id, String name) {
        super(id, name, UserRole.MANAGER);
    }
}
