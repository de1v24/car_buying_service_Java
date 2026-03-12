package CarDealer.model.order;

import CarDealer.model.user.Client;
import CarDealer.model.user.Manager;

public abstract class Order {
    private final Long id;
    private final Client client;
    private Manager manager;

    protected Order(Long id, Client client) {
        this.id = id;
        this.client = client;
    }

    public Long getId() {
        return id;
    }
    public Client getClient() {
        return client;
    }
    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }
}
