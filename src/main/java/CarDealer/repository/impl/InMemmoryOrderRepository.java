package CarDealer.repository.impl;

import CarDealer.model.order.Order;
import CarDealer.repository.OrderRepository;

import java.util.*;

public class InMemmoryOrderRepository implements OrderRepository {
    private final Map<Long, Order> storage = new HashMap<>();

    @Override
    public Order save(Order order) {
        storage.put(order.getId(), order);
        return order;
    }
    @Override
    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }
    @Override
    public List<Order> findAll() {
        return new ArrayList<>(storage.values());
    }
    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }

}
