package ru.chavkin.em.booking.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "aircrafts")
public record Aircraft(

        @Id
        @Column(name = "aircraft_code", length = 3, nullable = false)
        String aircraftCode,

        @Column(name = "model", nullable = false)
        String model,

        @Column(name = "range", nullable = false)
        Integer range,

        @OneToMany(mappedBy = "aircraft", fetch = FetchType.LAZY)
        List<Flight> flights,

        @OneToMany(mappedBy = "aircraft", fetch = FetchType.LAZY)
        List<Seat> seats

) {
}

