package CarDealer;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDateTime;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
public class TestDriveControllerIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreateTestDriveRequest() throws Exception {
        String creeperId = "e76e1db6-ed72-4b46-9875-c3303d4d0843";

        String carId = "66666666-6666-6666-6666-666666666666";
        String futureDate = LocalDateTime.now().plusDays(2).toString();

        String jsonPayload = """
                {
                  "carId": "%s",
                  "requestedDateTime": "%s"
                }
                """.formatted(carId, futureDate);

        mockMvc.perform(post("/api/test-drives")
                        .with(jwt().jwt(jwtBuilder -> jwtBuilder.claim("sub", creeperId))
                                .authorities(new SimpleGrantedAuthority("ROLE_USER"))
                        )
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.status").value("REQUESTED"))
                .andExpect(jsonPath("$.clientId").value(creeperId));
    }
}