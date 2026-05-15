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
@Getter
@Setter

public class CarModel extends BaseEntity {
    private String name;
}
