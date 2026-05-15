package CarDealer;

import CarDealer.grpc.car.CarListResponse;
import CarDealer.grpc.car.CarResponse;
import CarDealer.grpc.car.CarStorageServiceGrpc;
import CarDealer.grpc.car.EmptyRequest;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.client.autoconfigure.GrpcClientAutoConfiguration;
import net.devh.boot.grpc.server.autoconfigure.GrpcServerAutoConfiguration;
import net.devh.boot.grpc.server.autoconfigure.GrpcServerFactoryAutoConfiguration;
import net.devh.boot.grpc.server.service.GrpcService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.UUID;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "grpc.server.in-process-name=storage-test-server"
})
@ImportAutoConfiguration({
        GrpcServerAutoConfiguration.class,
        GrpcServerFactoryAutoConfiguration.class,
        GrpcClientAutoConfiguration.class
})
@AutoConfigureMockMvc
@Testcontainers
public class StorageCarsControllerIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    @Autowired
    private MockMvc mockMvc;

    private static boolean shouldThrowError = false;

    @BeforeEach
    void resetMock() {
        shouldThrowError = false;
    }

    @TestConfiguration
    static class TestConfig {
        @Bean
        public MockCarStorageService mockCarStorageService() {
            return new MockCarStorageService();
        }
    }

    @GrpcService
    public static class MockCarStorageService extends CarStorageServiceGrpc.CarStorageServiceImplBase {
        @Override
        public void getAvailableCars(EmptyRequest request, StreamObserver<CarListResponse> responseObserver) {
            if (shouldThrowError) {
                responseObserver.onError(Status.UNAVAILABLE.asRuntimeException());
                return;
            }

            CarResponse car = CarResponse.newBuilder()
                    .setId(UUID.randomUUID().toString())
                    .setModelName("Audi Q7 (Mock)")
                    .setColor("White")
                    .build();

            responseObserver.onNext(CarListResponse.newBuilder().addCars(car).build());
            responseObserver.onCompleted();
        }
    }

    @Test
    void shouldReturnCarsSuccessfully() throws Exception {
        mockMvc.perform(get("/api/v1/cars")
                        .with(jwt().authorities(new SimpleGrantedAuthority("ROLE_USER"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].modelName").value("Audi Q7 (Mock)"));
    }

    @Test
    void shouldReturn503WhenStorageServiceIsUnavailable() throws Exception {
        shouldThrowError = true;
        mockMvc.perform(get("/api/v1/cars")
                        .with(jwt().authorities(new SimpleGrantedAuthority("ROLE_USER"))))
                .andExpect(status().isServiceUnavailable());
    }
}