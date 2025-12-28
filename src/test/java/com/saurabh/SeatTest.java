package com.saurabh;

import junit.framework.TestCase;

public class SeatTest extends TestCase {

    Seat seat = new Seat("A1", SeatCategory.PLATINUM);

    public void setUp() throws Exception {
        super.setUp();
    }

    public void testGetSeatNumber() {
        assertEquals("A1", seat.getSeatNumber());
    }

    public void testGetCategory() {
        assertEquals(SeatCategory.PLATINUM, seat.getCategory());
    }

    public void testIsBooked() {
        assertFalse(seat.isBooked());
    }

    public void testDoubleBook() {
        seat.book();
        assertTrue(seat.isBooked());
    }
}