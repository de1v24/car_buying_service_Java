package CarDealer.model.user;

import CarDealer.model.enums.UserRole;

public class SystemAdmin extends User {
    public SystemAdmin(Long id, String name) {
        super(id, name, UserRole.SYSTEM_ADMIN);
    }
}
