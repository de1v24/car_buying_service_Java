package CarDealer.service.impl;

import CarDealer.exception.EntityNotFoundException;
import CarDealer.model.car.Car;
import CarDealer.model.car.CarConfiguration;
import CarDealer.model.order.CustomOrder;
import CarDealer.model.order.InStockOrder;
import CarDealer.model.order.Order;
import CarDealer.model.user.Client;
import CarDealer.model.user.Manager;
import CarDealer.model.enums.UserRole;
import CarDealer.repository.OrderRepository;
import CarDealer.repository.UserRepository;
import CarDealer.service.OrderService;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final Random random = new Random();

    private long orderIdCounter = 1L;

    public OrderServiceImpl(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @Override
    public InStockOrder createInStockOrder(Client client, Car car) {
        InStockOrder order = new InStockOrder(orderIdCounter++, client, car);
        assignRandomManager(order);
        orderRepository.save(order);
        return order;
    }

    @Override
    public CustomOrder createCustomOrder(Client client, CarConfiguration configuration) {
        CustomOrder order = new CustomOrder(orderIdCounter++, client, configuration);
        assignRandomManager(order);
        orderRepository.save(order);
        return order;
    }

    @Override
    public List<InStockOrder> getAllInStockOrders() {
        return orderRepository.findAll().stream().filter(order -> order instanceof InStockOrder)
                .map(order -> (InStockOrder) order).collect(Collectors.toList());
    }

    @Override
    public List<CustomOrder> getAllCustomOrders() {
        return orderRepository.findAll().stream().filter(order -> order instanceof CustomOrder)
                .map(order -> (CustomOrder) order).collect(Collectors.toList());
    }

    @Override
    public InStockOrder getInStockOrderById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Заказ с данным номером " + id + " не найден"));

        if (!(order instanceof InStockOrder)) {
            throw new EntityNotFoundException("Не является стоковым заказом");
        }
        return (InStockOrder) order;
    }

    @Override
    public CustomOrder getCustomOrderById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Заказ с данным номером " + id + " не найден"));

        if (!(order instanceof CustomOrder)) {
            throw new EntityNotFoundException("Не является кастомным заказом");
        }
        return (CustomOrder) order;
    }

    private void assignRandomManager(Order order) {
        List<Manager> managers = userRepository.findAll().stream().filter(user -> user.getRole() == UserRole.MANAGER)
                .map(user -> (Manager) user).toList();

        if (managers.isEmpty()) {
            throw new EntityNotFoundException("Нет менеджера");
        }

        Manager randomManager = managers.get(random.nextInt(managers.size()));
        order.setManager(randomManager);
    }
}
