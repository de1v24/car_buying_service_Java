package CarDealer;

import CarDealer.exception.EntityNotFoundException;
import CarDealer.model.car.Car;
import CarDealer.model.car.CarModel;
import CarDealer.model.enums.*;
import CarDealer.model.order.InStockOrder;
import CarDealer.model.user.Client;
import CarDealer.model.user.Manager;
import CarDealer.repository.impl.InMemmoryOrderRepository;
import CarDealer.repository.impl.InMemmoryUserRepository;
import CarDealer.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {
    private OrderServiceImpl orderService;
    private InMemmoryUserRepository userRepository;
    private InMemmoryOrderRepository orderRepository;

    private Client testClient;
    private Car testCar;

    @BeforeEach
    void setUp() {
        userRepository = new InMemmoryUserRepository();
        orderRepository = new InMemmoryOrderRepository();

        orderService = new OrderServiceImpl(orderRepository, userRepository);

        testClient = new Client(1L, "Данил Колбасенко");

        CarModel model = new CarModel("BMW M5", new BigDecimal("8000000"), BodyType.SUV, FuelType.DIESEL,
                TransmissionType.AUTOMATIC, DriveType.AWD, 300, new HashMap<>());

        testCar = new Car(100L, model, "S005IS", "Black", 3.0);
    }

    @Test
    @DisplayName("Успешное создане заказа на авто с назначением менеджера")
    void ShouldCreateInStockOrderAndAssignManager() {
        Manager manager = new Manager(2L, "Макс +100500");
        userRepository.save(manager);

        InStockOrder order = orderService.createInStockOrder(testClient, testCar);

        assertNotNull(order);
        assertEquals(testClient, order.getClient());
        assertEquals(testCar, order.getCar());

        assertNotNull(order.getManager());
        assertEquals("Макс +100500", order.getManager().getName());
        assertEquals(UserRole.MANAGER, order.getManager().getRole());
    }

    @Test
    @DisplayName("Ошибка, создание заказа, когда нет менеджера")
    void ShouldThrowExceptionWhenNoManagerAvailable() {
        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> {orderService.createInStockOrder(testClient, testCar);
        });

        assertTrue(exception.getMessage().contains("Нет менеджера"));
    }

    @Test
    @DisplayName("Ошибка, заказ не найден по ID, если не совпадает тип заказа")
    void ShouldThrowExceptionWhenGettingWrongTypeOfOrder() {
        userRepository.save(new Manager(2L, "Макс +100500"));

        InStockOrder savedOrder = orderService.createInStockOrder(testClient, testCar);
        Long orderId = savedOrder.getId();

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> {orderService.getCustomOrderById(orderId);
        });

        assertTrue(exception.getMessage().contains("Не является кастомным заказом"));
    }
}
