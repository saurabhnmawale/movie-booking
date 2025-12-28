package com.saurabh;

public class Seat {
    private String seatNumber;
    private SeatCategory category;
    private boolean booked;

    public Seat(String seatNumber, SeatCategory category) {
        this.seatNumber = seatNumber;
        this.category = category;
        this.booked = false;
    }

    public String getSeatNumber() {
        return seatNumber;
    }


    public SeatCategory getCategory() {
        return category;
    }

    public boolean isBooked() {
        return booked;
    }

    public void book() {
        this.booked = true;
    }
}
