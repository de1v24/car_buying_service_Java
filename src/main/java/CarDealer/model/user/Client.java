package CarDealer.model.user;

import CarDealer.model.enums.UserRole;

public class Client extends User {
    public Client(Long id, String name) {
        super(id, name, UserRole.CLIENT);
    }
}
