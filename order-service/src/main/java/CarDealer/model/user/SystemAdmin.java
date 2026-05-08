package CarDealer.model.user;

import CarDealer.model.enums.UserRole;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("SYSTEM_ADMIN")
@NoArgsConstructor
public class SystemAdmin extends User {
    public SystemAdmin(String name) {
        super(name, UserRole.SYSTEM_ADMIN);
    }
}
