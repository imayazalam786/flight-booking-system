package com.example.flightbooking.service;

import com.example.flightbooking.model.Flight;
import com.example.flightbooking.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {
    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public Flight getFlightById(Long id) {
        return flightRepository.findById(id).orElse(null);
    }

    public List<Flight> advancedSearch(String origin, String destination, String departureDate,
                                       Double minPrice, Double maxPrice) {
        return flightRepository.findAll().stream()
                .filter(f -> origin == null || origin.isEmpty() || f.getOrigin().equalsIgnoreCase(origin))
                .filter(f -> destination == null || destination.isEmpty() || f.getDestination().equalsIgnoreCase(destination))
                .filter(f -> {
                    if (departureDate == null || departureDate.isEmpty()) return true;
                    LocalDate searchDate = LocalDate.parse(departureDate);
                    return f.getDepartureTime().toLocalDate().equals(searchDate);
                })
                .filter(f -> minPrice == null || f.getPrice() >= minPrice)
                .filter(f -> maxPrice == null || f.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }
}
