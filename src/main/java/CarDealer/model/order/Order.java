package CarDealer.model.order;

import CarDealer.model.user.Client;
import CarDealer.model.user.Manager;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Order {
    private Long id;
    private final Client client;
    private Manager manager;

    protected Order(Long id, Client client) {
        this.id = id;
        this.client = client;
    }
}
