package CarDealer.model.user;

import CarDealer.model.enums.UserRole;

public abstract class User {
    private final Long id;
    private final String name;
    private final UserRole role;

    protected User(Long id, String name, UserRole role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public UserRole getRole() {
        return role;
    }
}
