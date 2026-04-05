package CarDealer.model.user;

import CarDealer.model.enums.UserRole;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("MANAGER")
@NoArgsConstructor
public class Manager extends User {
    public Manager(String name) {
        super(name, UserRole.MANAGER);
    }
}
