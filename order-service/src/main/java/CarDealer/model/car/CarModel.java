package CarDealer.model.car;

import CarDealer.model.entity.BaseEntity;
import CarDealer.model.enums.BodyType;
import CarDealer.model.enums.DriveType;
import CarDealer.model.enums.FuelType;
import CarDealer.model.enums.TransmissionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;
import java.util.Map;

@Entity
@Table(name = "car_models")
@SQLDelete(sql = "UPDATE car_models SET removed = true WHERE id=?")
@SQLRestriction("removed = false")
@Getter
@Setter
@NoArgsConstructor

public class CarModel extends BaseEntity {
    @Column(unique = true, nullable = false)
    private String name;
    private BigDecimal basePrice;
    @Enumerated(EnumType.STRING)
    private BodyType bodyType;
    @Enumerated(EnumType.STRING)
    private FuelType fuelType;
    @Enumerated(EnumType.STRING)
    private TransmissionType transmissionType;
    @Enumerated(EnumType.STRING)
    private DriveType driveType;
    private int horsePower;

    @ManyToMany
    @JoinTable(
            name = "car_model_base_parts",
            joinColumns = @JoinColumn(name = "car_model_id"),
            inverseJoinColumns = @JoinColumn(name = "part_id")
    )
    @MapKey(name = "category")
    private Map<String, Part> baseConfiguration;
}
