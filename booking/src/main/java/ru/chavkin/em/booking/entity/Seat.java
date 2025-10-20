package ru.chavkin.em.booking.entity;

import jakarta.persistence.*;
import ru.chavkin.em.booking.entity.embeddable.SeatId;

@Entity
@Table(name = "seats")
public record Seat(

        @EmbeddedId
        SeatId seatId,

        @Column(name = "fare_conditions", length = 10, nullable = false)
        String fareConditions,

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "aircraft_code", insertable = false, updatable = false)
        Aircraft aircraft

) {
}
