package CarDealer.model.order;

import CarDealer.model.car.Car;
import CarDealer.model.enums.OrderStatusInStock;
import CarDealer.model.user.Client;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class InStockOrder extends Order {
    private final Car car;
    private OrderStatusInStock status;

    public InStockOrder(Long id, Client client, Car car) {
        super(id, client);
        this.car = car;
        this.status = OrderStatusInStock.CREATED;
    }
}
