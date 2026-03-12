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

        if (booking.getNumChambre() < 1 || booking.getNumChambre() > 9) {
            throw new RuntimeException("Chambre doit être entre 1 et 9");
        }

        boolean dejaPrise = bookings.stream().anyMatch(b ->
                b.getNumChambre() == booking.getNumChambre() &&
                        b.getDateDeReservation().equals(booking.getDateDeReservation())
        );
        if (dejaPrise) throw new RuntimeException("Chambre non disponible");

        bookings.add(booking);
        return bookings;
    }
}
