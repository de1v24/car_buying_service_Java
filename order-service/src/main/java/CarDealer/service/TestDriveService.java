package CarDealer.service;

import CarDealer.model.TestDrive.TestDriveRequest;
import CarDealer.model.user.Client;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface TestDriveService {
    TestDriveRequest createRequest(Client client, UUID carId, LocalDateTime dateTime);
    void approveRequest(UUID requestId);
    void completeRequest(UUID requreId);
    void cancelRequest(UUID requreId);
    List<TestDriveRequest> getAllRequests();
}
