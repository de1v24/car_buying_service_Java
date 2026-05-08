package CarDealer.messaging;

import CarDealer.config.RabbitConfig;
import CarDealer.model.AssemblyOrder;
import CarDealer.repository.AssemblyOrderRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderMessageListener {
    private final ObjectMapper objectMapper;
    private final AssemblyOrderRepository assemblyOrderRepository;

    @RabbitListener(queues = RabbitConfig.STORAGE_QUEUE)
    public void processOrderEvent(String messagePayload) {
        log.info("Получено сообщение от OrderService: {}", messagePayload);

        try {
            JsonNode jsonNode = objectMapper.readTree(messagePayload);
            UUID sourceOrderId = UUID.fromString(jsonNode.get("orderId").asText());
            UUID carId = UUID.fromString(jsonNode.get("carId").asText());

            AssemblyOrder assemblyOrder = new AssemblyOrder();
            assemblyOrder.setSourceOrderId(sourceOrderId);
            assemblyOrder.setCarId(carId);
            assemblyOrder.setStatus("CREATED");

            assemblyOrderRepository.save(assemblyOrder);
            log.info("Успешно создан заказ на сборку для заказа {}", sourceOrderId);
        } catch (Exception e) {
            log.error("Ошибка обработки сообщения {}", messagePayload, e);

            throw new RuntimeException("Не удалось обработать сообщение", e);
        }
    }
}
