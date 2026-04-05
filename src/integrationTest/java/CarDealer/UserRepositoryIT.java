package CarDealer;

import CarDealer.model.enums.UserRole;
import CarDealer.model.user.Client;
import CarDealer.model.user.User;
import CarDealer.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Testcontainers
public class UserRepositoryIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveAndFindUser() {
        Client newClient = new Client("Иван Тестовый");

        User savedUser = userRepository.save(newClient);

        assertThat(savedUser.getId()).isNotNull();

        User foundUser = userRepository.findById(savedUser.getId()).orElse(null);

        assertThat(foundUser).isNotNull();
        assertThat(foundUser.getName()).isEqualTo("Иван Тестовый");
        assertThat(foundUser.getRole()).isEqualTo(UserRole.CLIENT);
    }
}