package ru.chavkin.em.booking.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "flights")
public record Flight (

        @Id
        @Column(name = "flight_id")
        Integer flightId,

        @Column(name = "flight_no", length = 6, nullable = false)
        String flightNo,

        @Column(name = "scheduled_departure", nullable = false)
        LocalDateTime scheduledDeparture,

        @Column(name = "scheduled_arrival", nullable = false)
        LocalDateTime scheduledArrival,

        @Column(name = "departure_airport", length = 3, nullable = false)
        String departureAirportCode,

        @Column(name = "arrival_airport", length = 3, nullable = false)
        String arrivalAirportCode,

        @Column(name = "status", length = 20, nullable = false)
        String status,

        @Column(name = "aircraft_code", length = 3, nullable = false)
        String aircraftCode,

        @Column(name = "actual_departure")
        LocalDateTime actualDeparture,

        @Column(name = "actual_arrival")
        LocalDateTime actualArrival,

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "departure_airport", insertable = false, updatable = false)
        Airport departureAirport,

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "arrival_airport", insertable = false, updatable = false)
        Airport arrivalAirport,

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "aircraft_code", insertable = false, updatable = false)
        Aircraft aircraft,

        @OneToMany(mappedBy = "flight", fetch = FetchType.LAZY)
        List<BoardingPass> boardingPasses,

        @OneToMany(mappedBy = "flight", fetch = FetchType.LAZY)
        List<TicketFlight> ticketFlights

){
}
