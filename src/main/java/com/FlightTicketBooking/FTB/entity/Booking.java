package com.FlightTicketBooking.FTB.entity;

import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name="bookings")
public class Booking {

    @Id
    @Column(name = "booking_id")
    private String bookingId;
    @Column(name = "username")
    private String username;
    @Column(name = "flight_number")
    private String flightNumber;

    @ElementCollection
    @CollectionTable(name = "booking_seats", joinColumns = @JoinColumn(name = "booking_id"))
    @Column(name = "seat_number")
    private List<String> seatNumber;

    @PrePersist
    public void generateId() {
        if (bookingId == null) {
            bookingId = UUID.randomUUID().toString().substring(0, 8);; // generate unique string, using shorter id intentionally
        }
    }

    public Booking(){};
    public Booking(String username, String flightNumber, List<String> seatNumber){
        this.username = username;
        this.flightNumber = flightNumber;
        this.seatNumber = seatNumber;
    }

    //Getters and Setters -- we can do this by using Jakarta persistence library - JPA

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

   public String getUsername(){
        return username;
    }

    public String getFlightNumber(){
        return flightNumber;
    }

    public List<String> getSeatNumber(){
        return seatNumber;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public void setSeatNumber(List<String> seatNumber) {
        this.seatNumber = seatNumber;
    }
}
