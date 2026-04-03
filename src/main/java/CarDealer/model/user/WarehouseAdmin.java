package CarDealer.model.user;

import CarDealer.model.enums.UserRole;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("WAREHOUSE_ADMIN")
@NoArgsConstructor

public class WarehouseAdmin extends User {
    public WarehouseAdmin(String name) {
        super(name, UserRole.WAREHOUSE_ADMIN);
    }
}
