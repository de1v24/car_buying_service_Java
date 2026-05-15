package CarDealer;

import CarDealer.config.RabbitConfig;
import CarDealer.model.AssemblyOrder;
import CarDealer.repository.AssemblyOrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.RabbitMQContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Duration;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

@SpringBootTest
@Testcontainers
public class StorageMessagingIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    @Container
    @ServiceConnection
    static RabbitMQContainer rabbit = new RabbitMQContainer("rabbitmq:3-management");

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private AssemblyOrderRepository assemblyOrderRepository;

    @Test
    void shouldCreateAssemblyOrderWhenMessageReceived() {
        UUID orderId = UUID.randomUUID();
        UUID carId = UUID.randomUUID();
        String payload = String.format("{\"orderId\":\"%s\", \"carId\":\"%s\"}", orderId, carId);

        rabbitTemplate.convertAndSend(RabbitConfig.ORDER_EXCHANGE, RabbitConfig.ROUTING_KEY, payload);

        await().atMost(Duration.ofSeconds(10)).untilAsserted(() -> {
            List<AssemblyOrder> orders = assemblyOrderRepository.findAll();

            assertThat(orders).anyMatch(o -> o.getSourceOrderId().equals(orderId));
        });

        System.out.println("Тест пройден: Сообщение получено, Заказ на сборку создан!");
    }
}