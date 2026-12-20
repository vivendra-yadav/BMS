public class Main {
    public static void main(String[] args) throws InterruptedException {
        Show show = new Show("Interstellar", "7:00 PM", "A1", "A2", "A3", "A4");
        BookingService bookingService = new BookingService();

        System.out.println("=== Show: " + show.getMovieName() + " | " + show.getShowTime() + " ===");
        show.printAvailableSeats();

        // Two users trying to book the SAME seat (A1) at the same time
        Thread user1 = new Thread(() -> bookingService.bookSeat(show, "A1", "User-1"));
        Thread user2 = new Thread(() -> bookingService.bookSeat(show, "A1", "User-2"));
        Thread user3 = new Thread(() -> bookingService.bookSeat(show, "A2", "User-3"));

        user1.start();
        user2.start();
        user3.start();

        user1.join();
        user2.join();
        user3.join();

        show.printAvailableSeats();
    }
}