package ru.chavkin.em.booking.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "bookings")
public record Booking(

        @Id
        @Column(name = "book_ref", length = 6)
        String bookRef,

        @Column(name = "book_date", nullable = false)
        LocalDateTime bookDate,

        @Column(name = "total_amount", nullable = false)
        Double totalAmount,

        @OneToMany(mappedBy = "booking", fetch = FetchType.LAZY)
        List<Ticket> tickets

) {
}
