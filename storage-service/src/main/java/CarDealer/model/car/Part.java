package CarDealer.model.car;

import CarDealer.model.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "parts")
@Getter
@Setter
public class Part extends BaseEntity {

    private String name;
    private String category;
    private int quantity;
}
