package CarDealer.model.order;

import CarDealer.model.car.Car;
import CarDealer.model.enums.OrderStatusInStock;
import CarDealer.model.user.Client;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("IN_STOCK")
@Getter
@Setter
@NoArgsConstructor
public class InStockOrder extends Order {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id")
    private Car car;

    @Enumerated(EnumType.STRING)
    private OrderStatusInStock status = OrderStatusInStock.CREATED;

    public InStockOrder(Client client, Car car) {
        super(client);
        this.car = car;
        this.status = OrderStatusInStock.CREATED;
    }
}
