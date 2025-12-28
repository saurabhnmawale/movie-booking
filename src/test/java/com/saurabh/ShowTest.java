package com.saurabh;

import junit.framework.TestCase;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ShowTest extends TestCase {


    public Map<String, Seat> createSeatMap(){
        Map<String, Seat> seat = new HashMap<>();
        seat.put("A1", new Seat("A1", SeatCategory.PLATINUM));
        seat.put("A2", new Seat("A2", SeatCategory.PLATINUM));
        seat.put("A3", new Seat("A3", SeatCategory.PLATINUM));

        seat.put("B1", new Seat("B1", SeatCategory.GOLD));
        seat.put("B2", new Seat("B2", SeatCategory.GOLD));

        seat.put("C1", new Seat("C1", SeatCategory.SILVER));

        return seat;
    }

    Show show = new Show(1, "1",createSeatMap());

    public void testGetShowNumber() {
        assertEquals(1, show.getShowNumber());
    }

    public void testGetSeats() {
        var gottenSeats = show.getSeats().stream().toList();
        List<String> seatNumbers = List.of("A1", "A2", "A3", "B1", "B2", "C1");
        assertTrue(gottenSeats.stream().map(Seat::getSeatNumber).allMatch(seatNumbers::contains));
    }

    public void testBookSeatsAndGetAvailableSeats() {
        show.bookSeats(List.of("A3", "B2", "C1"));

        var gottenSeats = show.getAvailableSeats();
        List<String> seatNumbers = List.of("A1", "A2", "B1");
        assertTrue(gottenSeats.stream().map(Seat::getSeatNumber).allMatch(seatNumbers::contains));
    }

    public void testIsSeatAvailable() {
        assertTrue(show.isSeatAvailable("A1"));
    }

}