package CarDealer.controller;

import CarDealer.model.AssemblyOrder;
import CarDealer.model.OutboxMessage;
import CarDealer.repository.AssemblyOrderRepository;
import CarDealer.repository.OutboxMessageRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/storage/assembly")
@RequiredArgsConstructor
@Slf4j
public class AssemblyOrderController {

    private final AssemblyOrderRepository assemblyOrderRepository;
    private final OutboxMessageRepository outboxMessageRepository;
    private final ObjectMapper objectMapper;

    @PatchMapping("/{id}/assemble")
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    @Transactional // Атомарная транзакция!
    public ResponseEntity<String> markAsAssembled(@PathVariable UUID id) {

        AssemblyOrder assemblyOrder = assemblyOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Заказ на сборку не найден"));

        if (!"CREATED".equals(assemblyOrder.getStatus())) {
            return ResponseEntity.badRequest().body("Заказ уже обработан");
        }

        assemblyOrder.setStatus("ASSEMBLED");
        assemblyOrderRepository.save(assemblyOrder);

        try {
            OutboxMessage message = new OutboxMessage();
            message.setEventType("OrderApproved");
            message.setTraceId(UUID.randomUUID().toString());

            String jsonPayload = objectMapper.writeValueAsString(
                    Map.of("orderId", assemblyOrder.getSourceOrderId(), "status", "OrderApproved")
            );
            message.setPayload(jsonPayload);

            outboxMessageRepository.save(message);
            log.info("Записано Outbox-сообщение OrderApproved для заказа {}", assemblyOrder.getSourceOrderId());

        } catch (Exception e) {
            log.error("Ошибка подготовки сообщения для Outbox", e);
            throw new RuntimeException("Ошибка сохранения сообщения");
        }

        return ResponseEntity.ok("Заказ успешно собран. Ответ отправлен через Outbox.");
    }
}