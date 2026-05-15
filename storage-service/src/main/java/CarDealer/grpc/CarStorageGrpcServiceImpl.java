package CarDealer.grpc;

import CarDealer.grpc.car.*;
import CarDealer.model.car.Car;
import CarDealer.repository.CarRepository;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.List;
import java.util.UUID;

@GrpcService
@RequiredArgsConstructor
@Slf4j
public class CarStorageGrpcServiceImpl extends CarStorageServiceGrpc.CarStorageServiceImplBase {
    private final CarRepository carRepository;

    @Override
    public void getAvailableCars(EmptyRequest request, StreamObserver<CarListResponse> responseObserver) {
        log.info("Получен gROC запрос на список всех машин");
        try {
            List<Car> cars = carRepository.findAll();

            CarListResponse.Builder responseBuilder = CarListResponse.newBuilder();

            for (Car car : cars) {
                responseBuilder.addCars(mapToCarResponse(car));
            }

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("Ошибка при получении заказа машин", e);
            responseObserver.onError(Status.INTERNAL.withDescription("Внутренняя ошибка сервера").withCause(e).asRuntimeException());
        }
    }

    @Override
    public void getCarById(CarRequest request, StreamObserver<CarResponse> responseObserver) {
        log.info("Получен gRPC запрос на машину с ID: {}", request.getCarId());
        try {
            UUID carId = UUID.fromString(request.getCarId());

            carRepository.findById(carId).ifPresent(car -> {
                responseObserver.onNext(mapToCarResponse(car));
                responseObserver.onCompleted();
            });
        } catch (IllegalArgumentException e) {
            responseObserver.onError(Status.INVALID_ARGUMENT.withDescription("Некорректный UUID машины").asRuntimeException());
        }
    }

    private  CarResponse mapToCarResponse(Car car) {
        return CarResponse.newBuilder()
                .setId(car.getId().toString())
                .setVin(car.getVin())
                .setColor(car.getColor())
                .setEngineVolume(car.getEngineVolume())
                .setModelName(car.getModel() != null ? car.getModel().getName() : "Unknown")
                .build();
    }
}
