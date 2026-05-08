package CarDealer.messaging;

import CarDealer.model.OutboxMessage;
import CarDealer.repository.OutboxMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class OutboxScheduler {

    private final OutboxMessageRepository outboxMessageRepository;
    private final RabbitTemplate rabbitTemplate;

    @Scheduled(fixedDelay = 5000)
    public void processOutbox() {
        List<OutboxMessage> messages = outboxMessageRepository.findByProcessedFalseOrderByCreatedAtAsc();

        for (OutboxMessage message : messages) {
            try {
                rabbitTemplate.convertAndSend("order.exchange", "order.approved", message.getPayload());

                message.setProcessed(true);
                outboxMessageRepository.save(message);

                log.info("Событие {} успешно отправлено (TraceId: {})", message.getEventType(), message.getTraceId());
            } catch (Exception e) {
                log.error("Ошибка отправки события {}", message.getId(), e);
            }
        }
    }
}
