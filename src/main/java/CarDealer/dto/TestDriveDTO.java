package CarDealer.dto;

import CarDealer.model.enums.TestDriveStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class TestDriveDTO {
    private UUID id;
    private LocalDateTime requestedDateTime;
    private TestDriveStatus status;
    private UUID carId;
    private UUID clientId;
}
