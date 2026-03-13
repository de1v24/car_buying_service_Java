package CarDealer;

import CarDealer.model.car.Car;
import CarDealer.model.car.CarModel;
import CarDealer.model.enums.BodyType;
import CarDealer.model.enums.DriveType;
import CarDealer.model.enums.FuelType;
import CarDealer.model.enums.TransmissionType;
import CarDealer.model.user.Client;
import CarDealer.model.user.Manager;
import CarDealer.repository.impl.InMemmoryOrderRepository;
import CarDealer.repository.impl.InMemmoryUserRepository;
import CarDealer.service.impl.OrderServiceImpl;

import java.math.BigDecimal;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        InMemmoryUserRepository userRepo = new InMemmoryUserRepository();
        InMemmoryOrderRepository orderRepo = new InMemmoryOrderRepository();
        OrderServiceImpl orderService = new OrderServiceImpl(orderRepo, userRepo);

        Manager manager = new Manager(100500L, "Макс");
        userRepo.save(manager);
        Client client = new Client(2004L, "Крипер");

        CarModel model = new CarModel("BMW X5", new BigDecimal("5000000"), BodyType.SUV,
                FuelType.GASOLINE, TransmissionType.AUTOMATIC, DriveType.AWD, 340, new HashMap<>());
        Car car = new Car(10101L, model, "U738EK", "Black", 3.0);
        var order = orderService.createInStockOrder(client, car);

        System.out.println("Заказ создан");
        System.out.println("ID заказа: " + order.getId());
        System.out.println("Клиент: " + order.getClient().getName());
        System.out.println("Менеджер: " + order.getManager().getName());
        System.out.println("Автомобиль: " + order.getCar().getModel().getName());

    }
}
