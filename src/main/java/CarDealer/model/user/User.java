package CarDealer.model.user;

import CarDealer.model.entity.BaseEntity;
import CarDealer.model.enums.UserRole;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "role", discriminatorType = DiscriminatorType.STRING)
@SQLDelete(sql = "UPDATE users SET removed = true WHERE id=?")
@SQLRestriction("removed = false")
@Getter
@Setter
@NoArgsConstructor
public abstract class User extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", insertable = false, updatable = false)
    private UserRole role;

    public User(String name, UserRole role) {
        this.name = name;
        this.role = role;
    }
}
