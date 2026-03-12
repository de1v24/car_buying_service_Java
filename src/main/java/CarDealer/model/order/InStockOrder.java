package CarDealer.model.order;

import CarDealer.model.car.Car;
import CarDealer.model.enums.OrderStatusInStock;
import CarDealer.model.user.Client;

public class InStockOrder extends Order {
    private final Car car;
    private OrderStatusInStock status;

    public InStockOrder(Long id, Client client, Car car) {
        super(id, client);
        this.car = car;
        this.status = OrderStatusInStock.CREATED;
    }

    public Car getCar() {
        return car;
    }
    public OrderStatusInStock getStatus(){
        return status;
    }
    public void setStatus(OrderStatusInStock status) {
        this.status = status;
    }
}
