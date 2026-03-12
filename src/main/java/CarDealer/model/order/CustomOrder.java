package CarDealer.model.order;

import CarDealer.model.car.CarConfiguration;
import CarDealer.model.enums.OrderStatusCustom;
import CarDealer.model.user.Client;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class CustomOrder extends Order {
    private final CarConfiguration configuration;
    private OrderStatusCustom status;

    public CustomOrder(Long id, Client client, CarConfiguration configuration) {
        super(id, client);
        this.configuration = configuration;
        this.status = OrderStatusCustom.CREATED;
    }

}
