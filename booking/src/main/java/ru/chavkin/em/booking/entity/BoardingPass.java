package ru.chavkin.em.booking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "boarding_passes")
public record BoardingPass(

        @Id
        @Column(name = "ticket_no", length = 13)
        String ticketNo,

        @Column(name = "flight_id")
        Integer flightId,

        @Column(name = "boarding_no", nullable = false)
        Integer boardingNo,

        @Column(name = "seat_no", length = 4, nullable = false)
        String seatNo,

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "ticket_no", insertable = false, updatable = false)
        Ticket ticket,

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "flight_no", insertable = false, updatable = false)
        Flight flight

) {
}
