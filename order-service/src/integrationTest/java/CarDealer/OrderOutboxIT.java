package CarDealer;

import CarDealer.model.OutboxMessage;
import CarDealer.model.order.InStockOrder;
import CarDealer.model.user.Client;
import CarDealer.repository.OutboxMessageRepository;
import CarDealer.repository.OrderRepository;
import CarDealer.repository.UserRepository;
import CarDealer.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.security.test.context.support.WithMockUser;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.RabbitMQContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Duration;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

@SpringBootTest
@Testcontainers
public class OrderOutboxIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    @Container
    @ServiceConnection
    static RabbitMQContainer rabbit = new RabbitMQContainer("rabbitmq:3-management");

    @Autowired
    private OrderServiceImpl orderService;

    @Autowired
    private OutboxMessageRepository outboxRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldSaveToOutboxWhenOrderPaid() {
        Client client = (Client) userRepository.findAll().stream()
                .filter(u -> u instanceof Client)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Нет клиентов в тестовой базе"));

        InStockOrder order = new InStockOrder();
        order.setClient(client);
        order.setCarId(UUID.randomUUID());
        order.setStatus(CarDealer.model.enums.OrderStatusInStock.CREATED);

        order = orderRepository.save(order);
        UUID orderId = order.getId();

        orderService.payForInStockOrder(orderId);

        await().atMost(Duration.ofSeconds(10)).untilAsserted(() -> {
            var messages = outboxRepository.findAll();
            assertThat(messages).isNotEmpty();

            boolean found = messages.stream()
                    .anyMatch(m -> m.getPayload().contains(orderId.toString()) && m.isProcessed());
            assertThat(found).isTrue();
        });

        System.out.println("Тест пройден успешно!");
    }
}