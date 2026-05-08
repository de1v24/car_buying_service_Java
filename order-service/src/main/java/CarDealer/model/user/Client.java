package CarDealer.model.user;

import CarDealer.model.enums.UserRole;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("CLIENT")
@NoArgsConstructor
public class Client extends User {
    public Client(String name) {
        super(name, UserRole.CLIENT);
    }
}
