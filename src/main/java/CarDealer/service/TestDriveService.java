package CarDealer.service;

import CarDealer.model.TestDrive.TestDriveRequest;
import CarDealer.model.car.Car;
import CarDealer.model.user.Client;

import java.time.LocalDateTime;
import java.util.List;

public interface TestDriveService {
    TestDriveRequest createRequest(Client client, Car car, LocalDateTime dateTime);
    void approveRequest(Long requestId);
    void completeRequest(Long requreId);
    void cancelRequest(Long requreId);
    List<TestDriveRequest> getAllRequests();
}
