package CarDealer.service;

import CarDealer.model.car.Car;
import CarDealer.model.car.CarConfiguration;
import CarDealer.model.order.CustomOrder;
import CarDealer.model.order.InStockOrder;
import CarDealer.model.user.Client;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    InStockOrder createInStockOrder(Client client, Car car);
    CustomOrder createCustomOrder(Client client, CarConfiguration config);
    List<InStockOrder> getAllInStockOrders();
    List<CustomOrder> getAllCustomOrders();
    InStockOrder getInStockOrderById(UUID id);
    CustomOrder getCustomOrderById(UUID id);
}
