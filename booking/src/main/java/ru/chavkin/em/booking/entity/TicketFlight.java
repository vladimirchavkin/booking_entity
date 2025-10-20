package ru.chavkin.em.booking.entity;

import jakarta.persistence.*;
import ru.chavkin.em.booking.entity.embeddable.TicketFlightId;

@Entity
@Table(name = "ticket_flights")
public record TicketFlight(

        @EmbeddedId
        TicketFlightId ticketFlightId,

        @Column(name = "fare_conditions", length = 10, nullable = false)
        String fareConditions,

        @Column(name = "amount", nullable = false)
        Double amount,

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "ticket_no", insertable = false, updatable = false)
        Ticket ticket,

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "flight_no", insertable = false, updatable = false)
        Flight flight

) {
}
