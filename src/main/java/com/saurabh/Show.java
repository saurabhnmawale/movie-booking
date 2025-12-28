package com.saurabh;

import java.util.*;
import java.util.stream.Collectors;

public class Show {
    private int showNumber;
    private String auditorium;
    private Map<String, Seat> seats = new LinkedHashMap<>();

    public Show(int showNumber, String auditorium, Map<String, Seat> seats) {
        this.showNumber = showNumber;
        this.auditorium = auditorium;
        this.seats = seats;
    }

    public int getShowNumber() {
        return showNumber;
    }

    public Collection<Seat> getSeats() {
        return seats.values();
    }

    public List<Seat> getAvailableSeats() {
        List<Seat> available = new ArrayList<>();
        /*for (Seat seat : seats.values()) {
            if (!seat.isBooked()) {
                available.add(seat);
            }
        }*/

        available = seats.values().stream().filter(seat -> !seat.isBooked()).collect(Collectors.toList());


        return available;
    }

    public boolean isSeatAvailable(String seatNumber) {
        return seats.containsKey(seatNumber) && !seats.get(seatNumber).isBooked();
    }

    public boolean bookSeats(List<String> seatNumber) {
        for (String seat : seatNumber) {
            if (!isSeatAvailable(seat)) {
                return false;
            }
        }
        for (String seat : seatNumber) {
            seats.get(seat).book();
        }
        return true;
    }

    public int calculateSubtotal(List<String> seatNumber) {
        int subtotal = 0;
        for (String s : seatNumber) {
            Seat seat = seats.get(s);
            if (seat != null) {
                subtotal += seat.getCategory().getPrice();
            }
        }
        return subtotal;
    }
}
