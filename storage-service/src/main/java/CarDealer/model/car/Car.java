package CarDealer.model.car;

import CarDealer.model.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "cars")
@Getter
@Setter
public class Car extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "car_model_id")
    private CarModel model;

    private String vin;
    private String color;
    private double engineVolume;
}
