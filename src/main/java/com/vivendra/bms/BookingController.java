package com.vivendra.bms;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final Show currentShow = new Show("Interstellar", "7:00 PM", "A1", "A2", "A3", "A4");
    private final BookingService bookingService = new BookingService();

    @GetMapping("/seats")
    public String getAvailableSeats() {
        return "Show: Interstellar (7:00 PM) - Seats: A1, A2, A3, A4. Use POST /api/bookings/reserve?user=Name&seatId=A1";
    }

    @PostMapping("/reserve")
    public String reserveSeat(@RequestParam String user, @RequestParam String seatId) {
        boolean success = bookingService.bookSeat(currentShow, seatId, user);
        return success
                ? user + ": Success! Seat " + seatId + " booked."
                : user + ": Failed! Seat " + seatId + " is already booked.";
    }
}