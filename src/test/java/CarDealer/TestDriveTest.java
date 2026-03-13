package CarDealer;

import CarDealer.exception.EntityNotFoundException;
import CarDealer.model.TestDrive.TestDriveRequest;
import CarDealer.model.car.Car;
import CarDealer.model.car.CarModel;
import CarDealer.model.enums.*;
import CarDealer.model.user.Client;
import CarDealer.repository.impl.InMemmoryTestDriveRepository;
import CarDealer.service.impl.TestDriveServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class TestDriveTest {
    private TestDriveServiceImpl testDriveService;
    private InMemmoryTestDriveRepository testDriveRepository;

    private Client client;
    private CarModel model;
    private Car car;

    @BeforeEach
    void setUp() {
        testDriveRepository = new InMemmoryTestDriveRepository();
        testDriveService = new TestDriveServiceImpl(testDriveRepository);

        client = new Client(1L, "Крипер 2004");

        model = new CarModel("Mercedes-Benz GLS", new BigDecimal("9000000"), BodyType.SUV, FuelType.GASOLINE,
                TransmissionType.AUTOMATIC, DriveType.AWD, 600, new HashMap<>());

        car = new Car(1000L, model, "123456", "silver", 6.8);
    }

    @Test
    @DisplayName("Успешное создание заявки на будущее время")
    void ShouldCreateRequestSuccessfully() {
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);

        TestDriveRequest request = testDriveService.createRequest(client, car, futureTime);

        assertNotNull(request);
        assertEquals(1L, request.getId());
        assertEquals(futureTime, request.getRequestedDateTime());
        assertEquals(client, request.getClient());
    }

    @Test
    @DisplayName("Ошибка при попытке назначить тест-драйв на прошедшее время")
    void ShouldThrowExceptionForPastDate() {
        LocalDateTime pastTime = LocalDateTime.now().minusDays(2);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> {testDriveService.createRequest(client, car, pastTime);
        });

        assertEquals("Нельзя назначить тест-драйв в прошлое", exception.getMessage());
    }

    @Test
    @DisplayName("Подтверждение заявки")
    void ShouldApproveRequest() {
        LocalDateTime testDriveTime = LocalDateTime.now().plusDays(2);
        TestDriveRequest request = testDriveService.createRequest(client, car, testDriveTime);
        testDriveService.approveRequest(request.getId());

        assertEquals(TestDriveStatus.CONFIRMED, request.getStatus());
    }

    @Test
    @DisplayName("Успешное выполнение тест-драйва")
    void ShouldCompleteRequest() {
        LocalDateTime testDriveTime = LocalDateTime.now().plusDays(2);
        TestDriveRequest request = testDriveService.createRequest(client, car, testDriveTime);

        testDriveService.completeRequest(request.getId());

        assertEquals(TestDriveStatus.COMPLETED, request.getStatus());
    }

    @Test
    @DisplayName("Ошибка, не существует тес-драйва с данным id")
    void ShouldThrowExceptionIfNotFound() {
        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> {testDriveService.approveRequest(39359L);
        });

        assertEquals("Заявка на тест-драйв не найдена", exception.getMessage());
    }
}
