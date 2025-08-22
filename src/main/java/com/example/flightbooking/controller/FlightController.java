package com.example.flightbooking.controller;

import com.example.flightbooking.model.Booking;
import com.example.flightbooking.model.Flight;
import com.example.flightbooking.model.User;
import com.example.flightbooking.repository.UserRepository;
import com.example.flightbooking.service.BookingService;
import com.example.flightbooking.service.FlightService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
public class FlightController {

    private final FlightService flightService;
    private final BookingService bookingService;
    private final UserRepository userRepository;

    public FlightController(FlightService flightService, BookingService bookingService, UserRepository userRepository) {
        this.flightService = flightService;
        this.bookingService = bookingService;
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("flights", flightService.getAllFlights());
        return "index";
    }

    @GetMapping("/search")
    public String searchFlights(
            @RequestParam(required = false) String origin,
            @RequestParam(required = false) String destination,
            @RequestParam(required = false) String departureDate,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String sortOrder,
            Model model) {

        List<Flight> flights = flightService.advancedSearch(origin, destination, departureDate, minPrice, maxPrice);

        if ("price".equalsIgnoreCase(sortBy)) {
            flights.sort((f1, f2) -> "desc".equalsIgnoreCase(sortOrder) ? Double.compare(f2.getPrice(), f1.getPrice()) : Double.compare(f1.getPrice(), f2.getPrice()));
        } else if ("departure".equalsIgnoreCase(sortBy)) {
            flights.sort((f1, f2) -> "desc".equalsIgnoreCase(sortOrder) ? f2.getDepartureTime().compareTo(f1.getDepartureTime()) : f1.getDepartureTime().compareTo(f2.getDepartureTime()));
        }

        model.addAttribute("flights", flights);
        return "index";
    }

    @GetMapping("/book/{id}")
    public String bookFlight(@PathVariable Long id, Model model) {
        Flight flight = flightService.getFlightById(id);
        model.addAttribute("flight", flight);
        model.addAttribute("booking", new Booking());
        return "booking";
    }

    @PostMapping("/bookFlight")
    public String saveBooking(@RequestParam Long flightId,
                              @RequestParam String passengerName,
                              @RequestParam String email,
                              @RequestParam int seats,
                              Principal principal) {
        Flight flight = flightService.getFlightById(flightId);
        Booking booking = new Booking();
        booking.setFlight(flight);
        booking.setPassengerName(passengerName);
        booking.setEmail(email);
        booking.setSeats(seats);

        if (principal != null) {
            String username = principal.getName();
            User user = userRepository.findByUsername(username);
            booking.setUser(user);
        }
        bookingService.saveBooking(booking);
        return "success";
    }

    @GetMapping("/bookings")
    public String viewBookings(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }
        String username = principal.getName();
        User user = userRepository.findByUsername(username);
        model.addAttribute("bookings", bookingService.getBookingsByUser(user));
        return "bookings";
    }
}
