package CarDealer.service.impl;

import CarDealer.exception.EntityNotFoundException;
import CarDealer.model.TestDrive.TestDriveRequest;
import CarDealer.model.car.Car;
import CarDealer.model.enums.TestDriveStatus;
import CarDealer.model.user.Client;
import CarDealer.repository.TestDriveRepository;
import CarDealer.service.TestDriveService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TestDriveServiceImpl implements TestDriveService {
    private final TestDriveRepository testDriveRepository;

    @Override
    @Transactional
    public TestDriveRequest createRequest(Client client, Car car, LocalDateTime dateTime) {
        if (dateTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Нельзя назначить тест-драйв в прошлое");
        }

        TestDriveRequest request = new TestDriveRequest(client, car, dateTime, TestDriveStatus.REQUESTED);
        return testDriveRepository.save(request);
    }

    @Override
    @Transactional
    public void approveRequest(UUID requestId) {
        TestDriveRequest request = findRequest(requestId);
        request.setStatus(TestDriveStatus.CONFIRMED);
        testDriveRepository.save(request);
    }

    @Override
    @Transactional
    public void completeRequest(UUID requestId) {
        TestDriveRequest request = findRequest(requestId);
        request.setStatus(TestDriveStatus.COMPLETED);
        testDriveRepository.save(request);
    }

    @Override
    @Transactional
    public void cancelRequest(UUID requestId) {
        TestDriveRequest request = findRequest(requestId);
        request.setStatus(TestDriveStatus.CANCELED);
        testDriveRepository.save(request);
    }

    @Override
    public List<TestDriveRequest> getAllRequests() {
        return testDriveRepository.findAll();
    }

    private TestDriveRequest findRequest(UUID id) {
        return testDriveRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Заявка на тест-драйв не найдена"));
    }
}
