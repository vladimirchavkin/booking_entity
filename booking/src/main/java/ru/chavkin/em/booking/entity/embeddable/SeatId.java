package ru.chavkin.em.booking.entity.embeddable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class SeatId implements Serializable {

    @Column(name = "aircraft_code", length = 3)
    private String aircraftCode;

    @Column(name = "seat_no")
    private String seatNo;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SeatId seatId = (SeatId) o;
        return Objects.equals(aircraftCode, seatId.aircraftCode) && Objects.equals(seatNo, seatId.seatNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(aircraftCode, seatNo);
    }
}
