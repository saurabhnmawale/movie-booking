package com.saurabh;

import com.saurabh.Show;
import com.saurabh.Seat;

import java.util.*;

import static com.saurabh.TaxService.*;

public class BookingService {
    private Map<Integer, Show> shows;
    private int totalRevenue = 0;
    private double totalServiceTax = 0;
    private double totalSwachhBharatCess = 0;
    private double totalKrishiKalyanCess = 0;

    public BookingService(Map<Integer, Show> shows) {
        this.shows = shows;
    }

    public Show getShow(int showNumber) {
        return shows.get(showNumber);
    }

    public boolean areAllSeatsAvailable(Show show, List<String> seatCodes, List<String> notAvailable) {
        boolean allAvailable = true;
        for (String code : seatCodes) {
            if (!show.isSeatAvailable(code)) {
                notAvailable.add(code);
                allAvailable = false;
            }
        }
        return allAvailable;
    }

    public void bookSeatsAndPrint(Show show, List<String> seatCodes) {
        int subtotal = show.calculateSubtotal(seatCodes);
        double serviceTax =  calculateServiceTax(subtotal);
        double swachhBharatCess = calculateSwachhBharatCess(subtotal);
        double krishiKalyanCess = calculateKrishiKalyanCess(subtotal);
        double total = subtotal + serviceTax + swachhBharatCess + krishiKalyanCess;

        show.bookSeats(seatCodes);

        // Print booking details
        System.out.println("Successfully Booked - Show " + show.getShowNumber());
        System.out.printf("Subtotal: Rs. %d%n", subtotal);
        System.out.printf("Service Tax @14%%: Rs. %.2f%n", serviceTax);
        System.out.printf("Swachh Bharat Cess @0.5%%: Rs. %.2f%n", swachhBharatCess);
        System.out.printf("Krishi Kalyan Cess @0.5%%: Rs. %.2f%n", krishiKalyanCess);
        System.out.printf("Total: Rs. %.0f%n", total);

        // Accumulate
        totalRevenue += subtotal;
        totalServiceTax += serviceTax;
        totalSwachhBharatCess += swachhBharatCess;
        totalKrishiKalyanCess += krishiKalyanCess;
    }

    public void printFinalRevenue() {
        System.out.println("Revenue: Rs. " + totalRevenue);
        System.out.printf("Service Tax: Rs. %.2f%n", totalServiceTax);
        System.out.printf("Swachh Bharat Cess: Rs. %.2f%n", totalSwachhBharatCess);
        System.out.printf("Krishi Kalyan Cess: Rs. %.2f%n", totalKrishiKalyanCess);
    }
}

