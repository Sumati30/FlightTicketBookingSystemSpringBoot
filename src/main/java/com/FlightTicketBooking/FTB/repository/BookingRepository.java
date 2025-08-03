package com.FlightTicketBooking.FTB.repository;

import com.FlightTicketBooking.FTB.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, String> {

    boolean existsBySeatNumberAndFlightNumber(String seatNumber, String flightNumber);
    Booking findByUsername(String username);

    List<Booking> findAllByFlightNumber(String flightNumber);

    @Override
    Optional<Booking> findById(String bookingId);

    @Override
    void deleteById(String bookingId);

    void deleteAllByUsername(String username);
}
