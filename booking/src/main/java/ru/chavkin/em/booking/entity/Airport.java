package ru.chavkin.em.booking.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "airports")
public record Airport(

        @Id
        @Column(name = "airport_code", nullable = false)
        String airportCode,

        @Column(name = "airport_name", nullable = false)
        String name,

        @Column(name = "city", nullable = false)
        String city,

        @Column(name = "longitude", nullable = false)
        Float longitude,

        @Column(name = "latitude", nullable = false)
        Float latitude,

        @Column(name = "timezone", nullable = false)
        String timeZone,

        @OneToMany(mappedBy = "departureAirport", fetch = FetchType.LAZY)
        List<Flight> departureFlights,

        @OneToMany(mappedBy = "departureAirport", fetch = FetchType.LAZY)
        List<Flight> arrivalFlights

) {
}
