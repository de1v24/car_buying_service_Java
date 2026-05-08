package CarDealer.service.impl;

import CarDealer.exception.EntityNotFoundException;
import CarDealer.model.OutboxMessage;
import CarDealer.model.car.CarConfiguration;
import CarDealer.model.enums.OrderStatusInStock;
import CarDealer.model.order.CustomOrder;
import CarDealer.model.order.InStockOrder;
import CarDealer.model.order.Order;
import CarDealer.model.user.Client;
import CarDealer.model.user.Manager;
import CarDealer.repository.OrderRepository;
import CarDealer.repository.OutboxMessageRepository;
import CarDealer.repository.UserRepository;
import CarDealer.security.SecurityUtils;
import CarDealer.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final Random random = new Random();
    private final OutboxMessageRepository outboxMessageRepository;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public InStockOrder createInStockOrder(Client client, UUID carId) {
        InStockOrder order = new InStockOrder(client, carId);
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
    @Transactional(readOnly = true)
    public List<InStockOrder> getAllInStockOrders() {
        if (SecurityUtils.hasRole("MANAGER") || SecurityUtils.hasRole("ADMIN")) {
            return orderRepository.findAllInStockOrders();
        } else {
            UUID currentUserId = SecurityUtils.getCurrentUserId();
            return orderRepository.findAllInStockOrders().stream().filter(order ->
                    order.getClient().getId().equals(currentUserId)).toList();
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomOrder> getAllCustomOrders() {
        if (SecurityUtils.hasRole("MANAGER") || SecurityUtils.hasRole("ADMIN")) {
            return orderRepository.findAllCustomOrder();
        } else {
            UUID currentUserId = SecurityUtils.getCurrentUserId();
            return orderRepository.findAllCustomOrder().stream().filter(order ->
                    order.getClient().getId().equals(currentUserId)).toList();
        }
    }

    @Override
    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER') or returnObject.client.id == T(CarDealer.security.SecurityUtils).getCurrentUserId()")
    public InStockOrder getInStockOrderById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заказ с ID " + id + " не найден"));

        if (!(order instanceof InStockOrder)) {
            throw new EntityNotFoundException("Заказ не является стоковым");
        }
        return (InStockOrder) order;
    }

    @Override
    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER') or returnObject.client.id == T(CarDealer.security.SecurityUtils).getCurrentUserId()")
    public CustomOrder getCustomOrderById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заказ с ID " + id + " не найден"));

        if (!(order instanceof CustomOrder)) {
            throw new EntityNotFoundException("Заказ не является кастомным");
        }
        return (CustomOrder) order;
    }

    @Transactional
    public void payForInStockOrder(UUID orderId) {
        InStockOrder order = (InStockOrder) orderRepository.findById(orderId).orElseThrow();

        order.setStatus(OrderStatusInStock.PAID);
        orderRepository.save(order);

        try {
            OutboxMessage message = new OutboxMessage();
            message.setEventType("OrderSentForApproval");
            message.setTraceId(UUID.randomUUID().toString());

            String jsonPayLoad = objectMapper.writeValueAsString(
                    Map.of("orderId", order.getId(), "carId", order.getCarId())
            );
            message.setPayload(jsonPayLoad);

            outboxMessageRepository.save(message);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка создания события", e);
        }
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