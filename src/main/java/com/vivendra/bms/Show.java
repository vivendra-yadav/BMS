package com.vivendra.bms;
import java.util.LinkedHashMap;
import java.util.Map;

public class Show {
    private final String movieName;
    private final String showTime;
    private final Map<String, Seat> seats = new LinkedHashMap<>();

    public Show(String movieName, String showTime, String... seatNumbers) {
        this.movieName = movieName;
        this.showTime = showTime;
        for (String seatNumber : seatNumbers) {
            seats.put(seatNumber, new Seat(seatNumber));
        }
    }

    public String getMovieName() {
        return movieName;
    }

    public String getShowTime() {
        return showTime;
    }

    public Seat getSeat(String seatNumber) {
        return seats.get(seatNumber);
    }

    public void printAvailableSeats() {
        System.out.print("Available seats: ");
        seats.values().stream()
                .filter(seat -> !seat.isBooked())
                .forEach(seat -> System.out.print(seat.getSeatNumber() + " "));
        System.out.println();
    }
}