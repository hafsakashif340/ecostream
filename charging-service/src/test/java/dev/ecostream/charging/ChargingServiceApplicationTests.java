package dev.ecostream.charging;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest
@Testcontainers
@ActiveProfiles("test")
class ChargingServiceApplicationTests {

    @Test
    void contextLoads() {
        // Verifies that the Spring context loads successfully
    }

}
