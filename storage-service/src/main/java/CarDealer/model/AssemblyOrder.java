package CarDealer.model;

import CarDealer.model.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "assembly_orders")
@Getter
@Setter
public class AssemblyOrder extends BaseEntity {
    private UUID sourceOrderId;
    private UUID carId;
    private String status;
}
