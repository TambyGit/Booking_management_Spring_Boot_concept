package com.boockingpkg.booking_mng;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {
    private final List<Booking> bookings = new ArrayList<>();

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public List<Booking> createBookings(Booking booking) {
        boolean dejaPrise = bookings.stream().anyMatch(b ->
                b.getNumChanmbre() == booking.getNumChanmbre() &&
                        b.getDateDeReservation().equals(booking.getDateDeReservation())
        );
        if (dejaPrise) throw new RuntimeException("Chambre non disponible");

        bookings.add(booking);
        return bookings;
    }
}
