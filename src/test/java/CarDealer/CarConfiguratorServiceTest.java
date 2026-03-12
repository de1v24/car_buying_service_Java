package CarDealer;

import CarDealer.exception.DomainValidationException;
import CarDealer.exception.IncompatibleComponentException;
import CarDealer.model.car.CarConfiguration;
import CarDealer.model.car.CarModel;
import CarDealer.model.car.Part;
import CarDealer.model.enums.BodyType;
import CarDealer.model.enums.DriveType;
import CarDealer.model.enums.FuelType;
import CarDealer.model.enums.TransmissionType;
import CarDealer.service.impl.CarConfiguratorServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
        engineV8 = new Part(1L, "V8 Engine", "Engine", 1000000, Set.of("BMW M5"));
        wheelsSport = new Part(2L, "Sport Wheels", "Wheels", -200000, Set.of("BMW M5"));
        Map<String, Part> baseConfig = new HashMap<>();
        baseConfig.put("Engine", null);
        baseConfig.put("Wheels", null);


        sedanModel = new CarModel("BMW M5", 5000000, BodyType.SEDAN, FuelType.GASOLINE,
                TransmissionType.AUTOMATIC, DriveType.AWD, 600, baseConfig);

    }

    @Test
    @DisplayName("Должен успешно создать конфигурацию, если все детали подходят")
    void ShouldConfigureCarSuccessfully() {
        List<Part> selectedParts = List.of(engineV8, wheelsSport);

        CarConfiguration configuration = configuratorService.configureCar(sedanModel, selectedParts);

        assertNotNull(configuration);
        assertEquals(5800000, configuration.getTotalPrice());
        assertEquals(sedanModel, configuration.getModel());
    }

    @Test
    @DisplayName("Ошибка, деталь несовместима с моделью машины")
    void ShouldThrowExceptionWhenPartIsIncompatible() {
        Part wrongEngine = new Part(3L, "Lada Engine", "Engine", 10000, Set.of("Lada Granta"));
        List<Part> selectedParts = List.of(wrongEngine, wheelsSport);

        assertThrows(IncompatibleComponentException.class, () -> {configuratorService.configureCar(sedanModel, selectedParts);}
                , "Должно выбросить исключение");
    }

    @Test
    @DisplayName("Ошибка, отсутсвует обязательный узел")
    void ShouldThrowExceptionWhenRequiredCategoryIsMissing() {
        List<Part> selectedParts = List.of(wheelsSport);

        assertThrows(DomainValidationException.class, () -> {configuratorService.configureCar(sedanModel, selectedParts);
        }, "Должно выбросить исклчение");
    }
}
