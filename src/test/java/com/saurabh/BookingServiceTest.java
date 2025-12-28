package com.saurabh;

import junit.framework.TestCase;
import com.saurabh.*;
import java.util.*;

public class BookingServiceTest extends TestCase {
    private BookingService bookingService;
    private Show show;

    protected void setUp() throws Exception {
        super.setUp();
        Map<String, Seat> seats = new HashMap<String, Seat>();
        seats.put("A1", new Seat("A1", SeatCategory.PLATINUM));
        seats.put("B1", new Seat("B1", SeatCategory.GOLD));
        Map<Integer, Show> shows = new HashMap<Integer, Show>();
        show = new Show(1, "Audi 1", seats);
        shows.put(1, show);
        bookingService = new BookingService(shows);
    }

    public void testGetShow() {
        assertEquals(show, bookingService.getShow(1));
        assertNull(bookingService.getShow(2));
    }

    public void testAreAllSeatsAvailable() {
        List<String> seatCodes = Arrays.asList("A1", "B1");
        List<String> notAvailable = new ArrayList<String>();
        assertTrue(bookingService.areAllSeatsAvailable(show, seatCodes, notAvailable));
        // Book a seat and check again
        show.bookSeats(Collections.singletonList("A1"));
        notAvailable.clear();
        assertFalse(bookingService.areAllSeatsAvailable(show, seatCodes, notAvailable));
        assertEquals(1, notAvailable.size());
        assertEquals("A1", notAvailable.get(0));
    }
}
