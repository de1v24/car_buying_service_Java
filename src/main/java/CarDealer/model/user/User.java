package CarDealer.model.user;

import CarDealer.model.enums.UserRole;
import lombok.Getter;

@Getter
public abstract class User {
    private final Long id;
    private final String name;
    private final UserRole role;

    protected User(Long id, String name, UserRole role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }
}
