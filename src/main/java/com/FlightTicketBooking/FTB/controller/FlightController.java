package com.FlightTicketBooking.FTB.controller;


import com.FlightTicketBooking.FTB.entity.Booking;
import com.FlightTicketBooking.FTB.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flight")
public class FlightController {

    @Autowired
    private FlightService flightService;

//    @PostMapping("/book")
//    public String bookTicket(@RequestBody Booking booking){
//        flightService.ticketBooking(booking.generateId(), booking.getUsername(), booking.getFlightNumber(), booking.getSeatNumber());
//        return "Booking Successfull!";
//    }

    @PostMapping("/reserve")
    public String reserveBooking(@RequestBody Booking booking){
        flightService.reserveTicket(booking);
        return "Seat Reserved Successfully!";
    }

    @DeleteMapping("/cancel/{id}")
    public String cancelReservation(@PathVariable("id") String bookingId){
        flightService.cancelBooking(bookingId);
        return "Seat Cancelled Succesfully!";
    }

    @GetMapping("/available")
    public List<String> getAvailableFlights(){
        return List.of("FL123", "FL124", "FL125", "FL126");
    }
    @GetMapping("/booking-history/{flightId}")
    public ResponseEntity<List<Booking>> getBookingHistory(@PathVariable("flightId") String flightId){
        List<Booking> bookings =  flightService.getBookingdata(flightId);
        return ResponseEntity.ok(bookings);
    }
}
