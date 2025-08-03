package com.FlightTicketBooking.FTB.service;


import com.FlightTicketBooking.FTB.entity.Booking;
import com.FlightTicketBooking.FTB.exception.SeatAlreadyBookedException;
import com.FlightTicketBooking.FTB.repository.BookingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;

@Service
public class FlightService {

    @Autowired
    private BookingRepository bookingRepository;

    private static final int MAX_SEATS = 100;
    private static final Logger logger = LoggerFactory.getLogger(FlightService.class);

    private final Set<String> allSeats = generateSeatNumber();

    private final Map<String, Booking> bookings = new HashMap<>();

    //Booking obj = new Booking()

    private Set<String> generateSeatNumber(){
        Set<String> seats = new HashSet<>();
        String[] seatLetters = {"A", "B", "C", "D", "E", "F"};
        int count = 1;
        while(seats.size() < MAX_SEATS){
            for(String s : seatLetters){
                seats.add(count + s);
                if(seats.size() == MAX_SEATS) break;
            }
            count++;
        }
        logger.info("Generated seats: {}", seats);
        //logger.debug("Flight: {}, Seat: {}", flightNumber, seatNumber);
        return seats;
    }

    public void reserveTicket(Booking booking){
        List<String> requestedSeats = booking.getSeatNumber();
        logger.info("Trying to book seat: {}", booking.getSeatNumber());
        for(String seat : requestedSeats){
            if(seat == null || !allSeats.contains(seat)){
                throw new IllegalArgumentException("Invalid Seat Number");
            }

            if(bookingRepository.existsBySeatNumberAndFlightNumber(seat, booking.getFlightNumber())){
                throw new SeatAlreadyBookedException("Seat Already Booked!");
            }
        }


        bookingRepository.save(booking);
        //bookings.put(username, new Booking(username, flightNumber, seatNumber));
    }

//    public void ticketBooking(String username, String flightNumber, String seatNumber) {
//        this.reserveTicket(username, flightNumber, seatNumber);
//    }

    public void cancelBooking(String bookingId) {
//        Booking booking = bookingRepository.findById(bookingId)
//                .orElseThrow(() -> new IllegalArgumentException("Booking not found with ID: " + bookingId));


        if (bookingId == null || bookingId.isBlank()) {
            throw new IllegalArgumentException("Invalid booking ID!");
        }

        boolean exists = bookingRepository.existsById(bookingId);
        if (!exists) {
            throw new IllegalArgumentException("Booking not found with ID: " + bookingId);
        }

        bookingRepository.deleteById(bookingId);
    }

    public List<Booking> getBookingdata(String flightId) {
        List<Booking> bookings = bookingRepository.findAllByFlightNumber(flightId);
        return bookings;
    }


//    public void cancelBooking(String username, String flightNumber, String seatNumber) {
//        Booking b = bookings.get(username);
//        if( b != null && b.getFlightNumber().equals(flightNumber) && b.getSeatNumber().equals(seatNumber)){
//            bookings.remove(username);
//        }else{
//            throw new IllegalArgumentException("Booking not found!");
//        }
//    }
}
