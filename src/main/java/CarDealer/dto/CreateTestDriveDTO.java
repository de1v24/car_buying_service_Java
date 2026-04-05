package CarDealer.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class CreateTestDriveDTO {
    private UUID carId;
    private UUID clientId;
    private LocalDateTime requestedDateTime;
}
