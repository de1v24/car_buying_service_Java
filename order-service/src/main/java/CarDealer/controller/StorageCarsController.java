package CarDealer.controller;

import CarDealer.grpc.car.*;
import io.grpc.StatusRuntimeException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/cars")
@Slf4j
@Tag(name = "Storage Cars (gRPC)", description = "Получение списка машин напрямую со склада")
public class StorageCarsController {
    @GrpcClient("storage-service-grpc")
    private CarStorageServiceGrpc.CarStorageServiceBlockingStub carStorageStub;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    @Operation(summary = "Получить список всех машин на складе")
    public ResponseEntity<List<Map<String, Object>>> getAvailableCars() {
        log.info("Запрашиваем список машин у StorageService по gRPC...");

        try {
            CarListResponse grpcResponse = carStorageStub.withDeadlineAfter(2, TimeUnit.SECONDS)
                    .getAvailableCars(EmptyRequest.newBuilder().build());

            List<Map<String, Object>> result = grpcResponse.getCarsList().stream()
                    .map(this::mapToDto)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(result);
        } catch (StatusRuntimeException e) {
            log.error("Ошибка вызова gRPC: {}", e.getStatus());

            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Сервис склада временно недоступен");
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    @Operation(summary = "Получить конкретную машину со склада по ID")
    public ResponseEntity<Map<String, Object>> getCarById(@PathVariable String id) {
        log.info("Запрашиваем машину {} у StorageService по gRPC...", id);

        try {
            CarResponse grpcResponse = carStorageStub.withDeadlineAfter(2, TimeUnit.SECONDS)
                    .getCarById(CarRequest.newBuilder().setCarId(id).build());

            return ResponseEntity.ok(mapToDto(grpcResponse));
        } catch (StatusRuntimeException e) {
            log.error("Ошибка вызова gRPC: {}", e.getStatus());
            if (e.getStatus().getCode() == io.grpc.Status.Code.NOT_FOUND) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Машина не найдена на складе");
            }

            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Сервис склада временно недоступен");
        }
    }

    private Map<String, Object> mapToDto(CarResponse grpcCar) {
        return Map.of(
                "id", grpcCar.getId(),
                "vin", grpcCar.getVin(),
                "color", grpcCar.getColor(),
                "engineVolume", grpcCar.getEngineVolume(),
                "modelName", grpcCar.getModelName()
        );
    }
}
