package CarDealer.service.impl;

import CarDealer.exception.EntityNotFoundException;
import CarDealer.model.car.Car;
import CarDealer.model.car.CarConfiguration;
import CarDealer.model.order.CustomOrder;
import CarDealer.model.order.InStockOrder;
import CarDealer.model.order.Order;
import CarDealer.model.user.Client;
import CarDealer.model.user.Manager;
import CarDealer.repository.OrderRepository;
import CarDealer.repository.UserRepository;
import CarDealer.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final Random random = new Random();

    @Override
    @Transactional
    public InStockOrder createInStockOrder(Client client, Car car) {
        InStockOrder order = new InStockOrder(client, car);
        assignRandomManager(order);
        return orderRepository.save(order);
    }

    @Override
    @Transactional
    public CustomOrder createCustomOrder(Client client, CarConfiguration configuration) {
        CustomOrder order = new CustomOrder(client, configuration);
        assignRandomManager(order);
        return orderRepository.save(order);
    }

    @Override
    public List<InStockOrder> getAllInStockOrders() {
        return orderRepository.findAllInStockOrders();
    }

    @Override
    public List<CustomOrder> getAllCustomOrders() {
        return orderRepository.findAllCustomOrder();
    }

    @Override
    public InStockOrder getInStockOrderById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заказ с ID " + id + " не найден"));

        if (!(order instanceof InStockOrder)) {
            throw new EntityNotFoundException("Заказ не является стоковым");
        }
        return (InStockOrder) order;
    }

    @Override
    public CustomOrder getCustomOrderById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заказ с ID " + id + " не найден"));

        if (!(order instanceof CustomOrder)) {
            throw new EntityNotFoundException("Заказ не является кастомным");
        }
        return (CustomOrder) order;
    }

    private void assignRandomManager(Order order) {
        List<Manager> managers = userRepository.findAll().stream()
                .filter(user -> user instanceof Manager)
                .map(user -> (Manager) user)
                .toList();

        if (managers.isEmpty()) {
            throw new EntityNotFoundException("Доступные менеджеры не найдены");
        }

        Manager randomManager = managers.get(random.nextInt(managers.size()));
        order.setManager(randomManager);
    }
}