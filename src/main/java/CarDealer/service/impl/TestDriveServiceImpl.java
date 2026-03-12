package CarDealer.service.impl;

import CarDealer.exception.EntityNotFoundException;
import CarDealer.model.TestDrive.TestDriveRequest;
import CarDealer.model.car.Car;
import CarDealer.model.enums.TestDriveStatus;
import CarDealer.model.user.Client;
import CarDealer.repository.TestDriveRepository;
import CarDealer.service.TestDriveService;

import java.time.LocalDateTime;
import java.util.List;

public class TestDriveServiceImpl implements TestDriveService {
    private final TestDriveRepository testDriveRepository;
    private long idCounter = 1L;

    public TestDriveServiceImpl(TestDriveRepository testDriveRepository) {
        this.testDriveRepository = testDriveRepository;
    }

    @Override
    public TestDriveRequest createRequest(Client client, Car car, LocalDateTime dateTime) {
        if (dateTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Нельзя назначить тест-драйв в прошлое");
        }

        TestDriveRequest request = new TestDriveRequest(idCounter++, client, car, dateTime);
        return testDriveRepository.save(request);
    }

    @Override
    public void approveRequest(Long requestId) {
        TestDriveRequest request = findRequest(requestId);
        request.setStatus(TestDriveStatus.CONFIRMED);
        testDriveRepository.save(request);
    }

    @Override
    public void completeRequest(Long requestId) {
        TestDriveRequest request = findRequest(requestId);
        request.setStatus(TestDriveStatus.COMPLETED);
        testDriveRepository.save(request);
    }

    @Override
    public void cancelRequest(Long requestId) {
        TestDriveRequest request = findRequest(requestId);
        request.setStatus(TestDriveStatus.CANCELED);
        testDriveRepository.save(request);
    }

    @Override
    public List<TestDriveRequest> getAllRequests() {
        return testDriveRepository.findAll();
    }

    private TestDriveRequest findRequest(Long id) {
        return testDriveRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Заявка на тест-драйв не найдена"));
    }
}
