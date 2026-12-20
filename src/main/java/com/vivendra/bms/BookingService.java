package com.vivendra.bms;
public class BookingService {

    // Synchronized method to prevent two threads from booking the same seat
    public synchronized boolean bookSeat(Show show, String seatNumber, String userName) {
        Seat seat = show.getSeat(seatNumber);
        if (seat == null) {
            System.out.println(userName + ": Seat " + seatNumber + " does not exist.");
            return false;
        }

        if (seat.isBooked()) {
            System.out.println(userName + ": Failed! Seat " + seatNumber + " is already booked.");
            return false;
        }

        // Simulate a slight delay (payment / DB check)
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        seat.book();
        System.out.println(userName + ": Success! Seat " + seatNumber + " booked for "
                + show.getMovieName() + " (" + show.getShowTime() + ").");
        return true;
    }
}