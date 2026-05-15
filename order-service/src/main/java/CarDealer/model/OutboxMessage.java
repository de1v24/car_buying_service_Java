package CarDealer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "outbox_messages")
@Getter
@Setter
public class OutboxMessage {
    @Id
    private UUID id = UUID.randomUUID();
    private Instant createdAt = Instant.now();
    private String eventType;
    private String payload;
    private String traceId;
    private boolean processed = false;
}
