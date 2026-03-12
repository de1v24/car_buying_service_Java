package CarDealer.model.TestDrive;

import CarDealer.model.car.Car;
import CarDealer.model.enums.TestDriveStatus;
import CarDealer.model.user.Client;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@Setter
public class TestDriveRequest {
    private Long id;
    private final Client client;
    private final Car car;
    private final LocalDateTime requestedDateTime;
    private TestDriveStatus status;
}
