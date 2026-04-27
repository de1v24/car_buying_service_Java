package CarDealer.controller;

import CarDealer.dto.CreateCustomOrderDTO;
import CarDealer.dto.CreateInStockOrderDTO;
import CarDealer.dto.CustomOrderDTO;
import CarDealer.dto.InStockOrderDTO;
import CarDealer.exception.EntityNotFoundException;
import CarDealer.mapper.OrderMapper;
import CarDealer.model.car.Car;
import CarDealer.model.car.CarConfiguration;
import CarDealer.model.order.CustomOrder;
import CarDealer.model.order.InStockOrder;
import CarDealer.model.user.Client;
import CarDealer.repository.CarConfigurationRepository;
import CarDealer.repository.CarRepository;
import CarDealer.repository.UserRepository;
import CarDealer.security.SecurityUtils;
import CarDealer.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Управление заказами автомобилей")
public class OrderController {
    private final OrderService orderService;
    private final UserRepository userRepository;
    private final CarRepository carRepository;
    private final CarConfigurationRepository carConfigurationRepository;
    private final OrderMapper orderMapper;

    @PostMapping("/in-stock")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @Operation(summary = "Создать заказ на стоковый автомобиль")
    public InStockOrderDTO createInStockOrder(@RequestBody CreateInStockOrderDTO dto) {
        UUID currentUserId = SecurityUtils.getCurrentUserId();
        Client client = (Client) userRepository.findById(currentUserId).orElseThrow(() -> new EntityNotFoundException("Клиент не найден"));
        Car car = carRepository.findById(dto.getCarId()).orElseThrow(() -> new EntityNotFoundException("Автомобиль не найден"));

        InStockOrder order = orderService.createInStockOrder(client, car);
        return orderMapper.toInStockOrderDTO(order);
    }

    @PostMapping("/custom")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @Operation(summary = "Создать заказ на кастомную комплектацию")
    public CustomOrderDTO createCustomOrder(@RequestBody CreateCustomOrderDTO dto) {
        UUID currentUserId = SecurityUtils.getCurrentUserId();
        Client client = (Client) userRepository.findById(currentUserId).orElseThrow(() -> new EntityNotFoundException("Клиент не найден"));
        CarConfiguration config = carConfigurationRepository.findById(dto.getConfigurationId()).orElseThrow(() -> new EntityNotFoundException("Комплекьация не найдена"));

        CustomOrder order = orderService.createCustomOrder(client, config);
        return orderMapper.toCustomOrderDTO(order);
    }

    @GetMapping("/in-stock")
    @Operation(summary = "Получить список всех заказов из стока")
    public List<InStockOrderDTO> getAllInStockOrders() {
        return orderMapper.toInStockOrderDTOList(orderService.getAllInStockOrders());
    }

    @GetMapping("/custom")
    @Operation(summary = "Получить список всех кастомных заказов")
    public List<CustomOrderDTO> getAllCustomOrders() {
        return orderMapper.toCustomOrderDTOList(orderService.getAllCustomOrders());
    }

    @GetMapping("/in-stock/{id}")
    @Operation(summary = "Получить стоковый заказ по ID")
    public InStockOrderDTO getInStockOrderById(@PathVariable UUID id) {
        return orderMapper.toInStockOrderDTO(orderService.getInStockOrderById(id));
    }

    @GetMapping("/custom/{id}")
    @Operation(summary = "Получить стоковый заказ по ID")
    public CustomOrderDTO getCustomOrderById(@PathVariable UUID id) {
        return orderMapper.toCustomOrderDTO(orderService.getCustomOrderById(id));
    }
}
