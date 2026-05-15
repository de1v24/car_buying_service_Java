package CarDealer.messaging;

import CarDealer.config.RabbitConfig;
import CarDealer.model.enums.OrderStatusInStock;
import CarDealer.model.order.InStockOrder;
import CarDealer.repository.OrderRepository;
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
public class StorageReplyListener {
    private final ObjectMapper objectMapper;
    private final OrderRepository orderRepository;

    @RabbitListener(queues = RabbitConfig.ORDER_REPLY_QUEUE)
    public void processStorageReply(String messagePayload) {
        try {
            JsonNode jsonNode = objectMapper.readTree(messagePayload);
            UUID orderId = UUID.fromString(jsonNode.get("orderId").asText());

            var orderOpt = orderRepository.findById(orderId);
            if (orderOpt.isEmpty()) {
                log.warn("ПОЛУЧЕН ОТВЕТ ДЛЯ НЕСУЩЕСТВУЮЩЕГО ЗАКАЗА: {}. Игнорирую.", orderId);
                return;
            }

            InStockOrder order = (InStockOrder) orderOpt.get();
            order.setStatus(OrderStatusInStock.READY_FOR_PICKUP);
            orderRepository.save(order);
            log.info("Статус клиентского заказа {} изменен на READY_FOR_PICKUP", orderId);

        } catch (Exception e) {
            log.error("Критическая ошибка обработки сообщения: {}", messagePayload, e);
        }
    }
}
