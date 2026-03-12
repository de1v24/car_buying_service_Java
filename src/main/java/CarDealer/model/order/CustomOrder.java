package CarDealer.model.order;

import CarDealer.model.car.CarConfiguration;
import CarDealer.model.enums.OrderStatusCustom;
import CarDealer.model.user.Client;

public class CustomOrder extends Order {
    private final CarConfiguration configuration;
    private OrderStatusCustom status;

    public CustomOrder(Long id, Client client, CarConfiguration configuration) {
        super(id, client);
        this.configuration = configuration;
        this.status = OrderStatusCustom.CREATED;
    }

    public CarConfiguration getConfiguration() {
        return configuration;
    }
    public OrderStatusCustom getStatus() {
        return status;
    }
    public void setStatus(OrderStatusCustom status) {
        this.status = status;
    }

}
