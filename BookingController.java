import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final Show currentShow = new Show("Interstellar", "7:00 PM", 4);
    private final BookingService bookingService = new BookingService();

    @GetMapping("/seats")
    public String getAvailableSeats() {
        return currentShow.getAvailableSeatsSummary();
    }

    @PostMapping("/reserve")
    public String reserveSeat(@RequestParam String user, @RequestParam String seatId) {
        boolean success = bookingService.bookSeat(currentShow, seatId);
        return success
                ? user + ": Success! Seat " + seatId + " booked."
                : user + ": Failed! Seat " + seatId + " is already booked.";
    }
}