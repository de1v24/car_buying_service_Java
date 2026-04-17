package CarDealer.controller;

import CarDealer.dto.CreateTestDriveDTO;
import CarDealer.dto.TestDriveDTO;
import CarDealer.exception.EntityNotFoundException;
import CarDealer.mapper.TestDriveMapper;
import CarDealer.model.TestDrive.TestDriveRequest;
import CarDealer.model.car.Car;
import CarDealer.model.user.Client;
import CarDealer.repository.CarRepository;
import CarDealer.repository.UserRepository;
import CarDealer.security.SecurityUtils;
import CarDealer.service.TestDriveService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/test-drives")
@RequiredArgsConstructor
@Tag(name = "Test Drives", description = "Управление заявками на тест-драйв")
public class TestDriveController {
    private final TestDriveService testDriveService;
    private final UserRepository userRepository;
    private final CarRepository carRepository;
    private final TestDriveMapper testDriveMapper;

    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @Operation(summary = "Создать новую заявку на тест-драйв")
    public TestDriveDTO createRequest(@RequestBody CreateTestDriveDTO dto) {
        UUID currentUserId = SecurityUtils.getCurrentUserId();
        Client client = (Client) userRepository.findById(currentUserId)
                .orElseThrow(() -> new EntityNotFoundException("Клиент не найден"));
        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() -> new EntityNotFoundException("Машина не найдена"));

        TestDriveRequest request = testDriveService.createRequest(client, car, dto.getRequestedDateTime());
        return testDriveMapper.toDTO(request);
    }

    @GetMapping
    @Operation(summary = "Получить все заявки")
    private List<TestDriveDTO> getAllRequests() {
        return testDriveMapper.toDTOList(testDriveService.getAllRequests());
    }

    @PatchMapping("/{id}/approve")
    @Operation(summary = "Подтвердить заявку")
    public void approveRequest(@PathVariable UUID id) {
        testDriveService.completeRequest(id);
    }

    @PatchMapping("/{id}/cancel")
    @Operation(summary = "отменить заявку")
    public void cancelRequest(@PathVariable UUID id) {
        testDriveService.cancelRequest(id);
    }
}
