package CarDealer.model.order;

import CarDealer.model.enums.OrderStatusInStock;
import CarDealer.model.user.Client;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@DiscriminatorValue("IN_STOCK")
@Getter
@Setter
@NoArgsConstructor
public class InStockOrder extends Order {

    @Column(name = "car_id")
    private UUID carId;

    @Enumerated(EnumType.STRING)
    private OrderStatusInStock status = OrderStatusInStock.CREATED;

    public InStockOrder(Client client, UUID carId) {
        super(client);
        this.carId = carId;
    }
}
