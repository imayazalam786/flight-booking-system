package com.example.flightbooking;

import com.example.flightbooking.model.Flight;
import com.example.flightbooking.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class FlightBookingApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlightBookingApplication.class, args);
    }

    @Bean
    CommandLineRunner run(FlightRepository flightRepository) {
        return args -> {
            if (flightRepository.count() == 0) {
                flightRepository.save(new Flight(null, "AI101", "New York", "London",
                        LocalDateTime.of(2025, 8, 20, 9, 0),
                        LocalDateTime.of(2025, 8, 20, 17, 0), 500));
                flightRepository.save(new Flight(null, "BA202", "London", "Paris",
                        LocalDateTime.of(2025, 8, 21, 10, 0),
                        LocalDateTime.of(2025, 8, 21, 12, 0), 200));
                flightRepository.save(new Flight(null, "DL303", "Paris", "Rome",
                        LocalDateTime.of(2025, 8, 22, 14, 0),
                        LocalDateTime.of(2025, 8, 22, 16, 0), 250));
                flightRepository.save(new Flight(null, "UA404", "Rome", "Berlin",
                        LocalDateTime.of(2025, 8, 23, 8, 0),
                        LocalDateTime.of(2025, 8, 23, 10, 30), 300));
                flightRepository.save(new Flight(null, "LH505", "Berlin", "Tokyo",
                        LocalDateTime.of(2025, 8, 24, 11, 0),
                        LocalDateTime.of(2025, 8, 25, 6, 0), 900));
            }
        };
    }
}
