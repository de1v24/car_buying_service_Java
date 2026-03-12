package CarDealer.model.TestDrive;

import CarDealer.model.car.Car;
import CarDealer.model.enums.TestDriveStatus;
import CarDealer.model.user.Client;

import java.time.LocalDateTime;

public class TestDriveRequest {
    private final Long id;
    private final Client client;
    private final Car car;
    private final LocalDateTime requestedDateTime;
    private TestDriveStatus status;

    public TestDriveRequest(Long id, Client client, Car car, LocalDateTime requestedDateTime) {
        this.id = id;
        this.client = client;
        this.car = car;
        this.requestedDateTime = requestedDateTime;
        this.status = TestDriveStatus.REQUESTED;
    }

    public Long getId() {
        return id;
    }
    public Client getClient() {
        return client;
    }
    public Car getCar() {
        return car;
    }
    public LocalDateTime getRequestedDateTime() {
        return requestedDateTime;
    }
    public TestDriveStatus getStatus() {
        return status;
    }
    public void setStatus(TestDriveStatus status) {
        this.status = status;
    }
}
