package ru.chavkin.em.booking.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "tickets")
public record Ticket(

        @Id
        @Column(name = "ticket_no", length = 13)
        String ticketNo,

        @Column(name = "book_ref", length = 6, nullable = false)
        String bookRef,

        @Column(name = "passenger_id", length = 20, nullable = false)
        String passengerId,

        @Column(name = "passenger_name", nullable = false)
        String passengerName,

        @Column(name = "contact_data")
        String contactData,

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "book_ref", insertable = false, updatable = false)
        Booking booking,

        @OneToMany(mappedBy = "ticket", fetch = FetchType.LAZY)
        List<BoardingPass> boardingPasses,

        @OneToMany(mappedBy = "ticket", fetch = FetchType.LAZY)
        List<TicketFlight> ticketFlights

) {
}
