package com.saurabh;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<Integer, Show> shows = setupShows();
        BookingService bookingService = new BookingService(shows);

        while (true) {
            int showNumber = InputUtil.getInt("Enter Show no: ");
            Show show = bookingService.getShow(showNumber);

            if (show == null) {
                System.out.println("Invalid show number!");
                continue;
            }

            // Print available seats
            System.out.println("Available Seats:");
            printAvailableSeats(show);

            // Input seats
            String seatInput = InputUtil.getString("Enter seats: ");
            List<String> seatCodes = InputUtil.parseSeats(seatInput);

            // Check seat availability
            List<String> notAvailable = new ArrayList<>();
            if (!bookingService.areAllSeatsAvailable(show, seatCodes, notAvailable)) {
                System.out.print(String.join(", ", notAvailable));
                System.out.println(" Not available, Please select different seats");
            } else {
                bookingService.bookSeatsAndPrint(show, seatCodes);
            }

            String cont = InputUtil.getString("Would you like to continue (Yes/No): ");
            if (!cont.equalsIgnoreCase("Yes")) {
                break;
            }
        }
        // Print total revenue
        System.out.println("Total Sales:");
        bookingService.printFinalRevenue();
    }

    /*private static void printAvailableSeats(Show show) {
        List<Seat> availableSeats = show.getAvailableSeats();
        for (Seat seat : availableSeats) {
            System.out.print(seat.getSeatNumber() + " ");
        }
        System.out.println();
    }*/

    private static void printAvailableSeats(Show show) {
        Collection<Seat> availableSeats = show.getSeats();
        for (Seat seat : availableSeats) {
            if(seat.isBooked()){
                System.out.print("["+seat.getSeatNumber()+"]" + " ");
            } else {
                System.out.print(seat.getSeatNumber() + " ");
            }
        }
        System.out.println();
    }

    private static Map<Integer, Show> setupShows() {
        Map<Integer, Show> shows = new HashMap<>();
        // Show 1
        shows.put(1, new Show(1, "Audi 1", createSeats(
                Arrays.asList("A1","A2","A3","A4","A5","A6","A7","A8","A9"),
                Arrays.asList("B1","B2","B3","B4","B5","B6"),
                Arrays.asList("C2","C3","C4","C5","C6","C7")
        )));
        // Show 2
        shows.put(2, new Show(2, "Audi 2", createSeats(
                Arrays.asList("A1","A2","A3","A4","A5","A6","A7"),
                Arrays.asList("B2","B3","B4","B5","B6"),
                Arrays.asList("C1","C2","C3","C4","C5","C6","C7")
        )));
        // Show 3
        shows.put(3, new Show(3, "Audi 3", createSeats(
                Arrays.asList("A1","A2","A3","A4","A5","A6","A7"),
                Arrays.asList("B1","B2","B3","B4","B5","B6","B7","B8"),
                Arrays.asList("C1","C2","C3","C4","C5","C6","C7","C8","C9")
        )));
        return shows;
    }

    private static Map<String, Seat> createSeats(List<String> platinum, List<String> gold, List<String> silver) {
        Map<String, Seat> seats = new LinkedHashMap<>();
        for (String code : platinum) {
            seats.put(code, new Seat(code, SeatCategory.PLATINUM));
        }
        for (String code : gold) {
            seats.put(code, new Seat(code, SeatCategory.GOLD));
        }
        for (String code : silver) {
            seats.put(code, new Seat(code, SeatCategory.SILVER));
        }
        return seats;
    }
}

