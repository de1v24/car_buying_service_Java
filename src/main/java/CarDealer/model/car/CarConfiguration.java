package CarDealer.model.car;

import CarDealer.model.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;
import java.util.Map;

@Entity
@Table(name = "car_configurations")
@SQLDelete(sql = "UPDATE car_configurations SET removed = true WHERE id=?")
@SQLRestriction("removed = false")
@Getter
@Setter
@NoArgsConstructor

public class CarConfiguration extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_model_id")
    private CarModel model;

    @ManyToMany
    @JoinTable(
            name = "car_configuration_parts",
            joinColumns = @JoinColumn(name = "configuration_id"),
            inverseJoinColumns = @JoinColumn(name = "part_id")
    )
    @MapKey(name = "category")
    private Map<String, Part> selectedParts;

    public CarConfiguration(CarModel model, Map<String, Part> selectedParts) {
        this.model = model;
        this.selectedParts = selectedParts;
    }

    public BigDecimal getTotalPrice() {
        return selectedParts.values().stream().map(Part::getExtraPrice).reduce(model.getBasePrice(), BigDecimal::add);
    }
}
