package dev.ecostream.charging;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * EcoStream Charging Service
 * 
 * Main entry point for the EV Charging Session Management microservice.
 * This service handles real-time charging session management, demonstrating:
 * - Java 21 Virtual Threads for high-concurrency handling
 * - Clean/Hexagonal Architecture
 * - Event-driven design with Transactional Outbox pattern
 * 
 * @author EcoStream Team
 * @since 1.0.0
 */
@SpringBootApplication
public class ChargingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChargingServiceApplication.class, args);
    }

}
