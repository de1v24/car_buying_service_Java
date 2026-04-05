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
@SQLDelete(sql = "UPDATE parts SET removed = true WHERE id=?")
@SQLRestriction("removed = false")
@Getter
@Setter
@NoArgsConstructor
public class Part extends BaseEntity {

    private String name;
    private String category;
    private BigDecimal extraPrice;

    @ManyToMany
    @JoinTable(
            name = "part_compatible_models",
            joinColumns = @JoinColumn(name = "part_id"),
            inverseJoinColumns = @JoinColumn(name = "car_model_id")
    )
    private Set<CarModel> compatibleModels = new HashSet<>();

    public boolean isCompatibleWith(String modelName) {
        return compatibleModels.stream().anyMatch(m -> m.getName().equals(modelName));
    }
}
