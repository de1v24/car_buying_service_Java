/*
package CarDealer;

import CarDealer.exception.DomainValidationException;
import CarDealer.exception.IncompatibleComponentException;
import CarDealer.model.car.CarConfiguration;
import CarDealer.model.car.CarModel;
import CarDealer.model.car.Part;
import CarDealer.model.enums.*;
import CarDealer.service.impl.CarConfiguratorServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class CarConfiguratorServiceTest {
    private CarConfiguratorServiceImpl configuratorService;
    private CarModel sedanModel;
    private Part engineV8;
    private Part wheelsSport;

    @BeforeEach
    void setUp() {
        configuratorService = new CarConfiguratorServiceImpl();
        engineV8 = new Part(1L, "V8 Engine", "Engine", new BigDecimal("1000000"), Set.of("BMW M5"));
        wheelsSport = new Part(2L, "Sport Wheels", "Wheels", new BigDecimal("200000"), Set.of("BMW M5"));

        Part defaultEngine = new Part(10L, "V6 Engine", "Engine", BigDecimal.ZERO, Set.of("BMW M5"));
        Part defaultWheels = new Part(11L, "Standard Wheels", "Wheels", BigDecimal.ZERO, Set.of("BMW M5"));

        Map<String, Part> baseConfig = new HashMap<>();
        baseConfig.put("Engine", defaultEngine);
        baseConfig.put("Wheels", defaultWheels);

        sedanModel = new CarModel("BMW M5", new BigDecimal("5000000"), BodyType.SEDAN, FuelType.GASOLINE,
                TransmissionType.AUTOMATIC, DriveType.AWD, 600, baseConfig);
    }

    @Test
    @DisplayName("Должен успешно создать конфигурацию, если все детали подходят")
    void ShouldConfigureCarSuccessfully() {
        List<Part> selectedParts = List.of(engineV8, wheelsSport);

        CarConfiguration configuration = configuratorService.configureCar(sedanModel, selectedParts);

        assertNotNull(configuration);
        assertEquals(new BigDecimal("6200000"), configuration.getTotalPrice());
        assertEquals(sedanModel, configuration.getModel());
    }

    @Test
    @DisplayName("Ошибка, деталь несовместима с моделью машины")
    void ShouldThrowExceptionWhenPartIsIncompatible() {
        Part wrongEngine = new Part(3L, "Lada Engine", "Engine", new BigDecimal("10000"), Set.of("Lada Granta"));
        List<Part> selectedParts = List.of(wrongEngine, wheelsSport);

        assertThrows(IncompatibleComponentException.class, () -> configuratorService.configureCar(sedanModel, selectedParts),
                "Должно выбросить исключение");
    }

    @Test
    @DisplayName("Ошибка, отсутствует обязательный узел")
    void ShouldThrowExceptionWhenRequiredCategoryIsMissing() {
        List<Part> selectedParts = List.of(wheelsSport);

        Exception exception = assertThrows(DomainValidationException.class, () -> configuratorService.configureCar(sedanModel, selectedParts),
                "Должно выбросить исключение");
        assertTrue(exception.getMessage().contains("Отсутствует обязательный узел"));
    }

    @Test
    @DisplayName("Ошибка, выбрано две детали из одной категории")
    void ShouldThrowExceptionWhenDuplicateCategory() {
        Part anotherWheels = new Part(4L, "Offroad Wheels", "Wheels", new BigDecimal("50000"), Set.of("BMW M5"));
        List<Part> selectedParts = List.of(engineV8, wheelsSport, anotherWheels);

        Exception exception = assertThrows(DomainValidationException.class, () -> configuratorService.configureCar(sedanModel, selectedParts));
        assertTrue(exception.getMessage().contains("Выбрано более одной детали из категории"));
    }
}
 */