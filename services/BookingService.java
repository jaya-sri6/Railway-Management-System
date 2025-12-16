package services;

import models.Booking;
import models.Passenger;
import models.Train;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Service class to manage booking operations
 */
public class BookingService {
    private HashMap<String, Booking> bookings;
    private TrainService trainService;
    private PassengerService passengerService;

    public BookingService(TrainService trainService, PassengerService passengerService) {
        this.bookings = new HashMap<>();
        this.trainService = trainService;
        this.passengerService = passengerService;
    }

    public Booking createBooking(String passengerId, String trainId, int numSeats) {
        Passenger passenger = passengerService.getPassengerById(passengerId);
        Train train = trainService.getTrainById(trainId);

        if (passenger == null) {
            System.out.println("Error: Passenger not found. Please register first.");
            return null;
        }

        if (train == null) {
            System.out.println("Error: Train not found.");
            return null;
        }

        if (!train.bookSeats(numSeats)) {
            System.out.println("Error: Not enough seats available. Available: " + train.getAvailableSeats());
            return null;
        }

        String bookingId = generateBookingId();
        double totalFare = train.getFarePerSeat() * numSeats;
        Booking booking = new Booking(bookingId, passengerId, trainId, numSeats, totalFare);
        
        bookings.put(bookingId, booking);
        passenger.addBooking(bookingId);

        return booking;
    }

    public boolean cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        
        if (booking == null) {
            System.out.println("Error: Booking not found.");
            return false;
        }

        if (booking.getStatus().equals("CANCELLED")) {
            System.out.println("Error: Booking is already cancelled.");
            return false;
        }

        Train train = trainService.getTrainById(booking.getTrainId());
        if (train != null) {
            train.cancelSeats(booking.getNumSeats());
        }

        Passenger passenger = passengerService.getPassengerById(booking.getPassengerId());
        if (passenger != null) {
            passenger.removeBooking(bookingId);
        }

        booking.cancelBooking();
        return true;
    }

    public Booking getBookingById(String bookingId) {
        return bookings.get(bookingId);
    }

    public ArrayList<Booking> getAllBookings() {
        return new ArrayList<>(bookings.values());
    }

    public ArrayList<Booking> getBookingsByPassenger(String passengerId) {
        ArrayList<Booking> result = new ArrayList<>();
        for (Booking booking : bookings.values()) {
            if (booking.getPassengerId().equals(passengerId)) {
                result.add(booking);
            }
        }
        return result;
    }

    public void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings found.");
            return;
        }
        System.out.println("\n" + "=".repeat(105));
        System.out.printf("| %-10s | %-10s | %-8s | %-5s | %-10s | %-16s | %-10s |\n",
                "Booking ID", "Passenger", "Train", "Seats", "Total Fare", "Booking Date", "Status");
        System.out.println("=".repeat(105));
        for (Booking booking : bookings.values()) {
            System.out.println(booking);
        }
        System.out.println("=".repeat(105));
    }

    public void displayBookingDetails(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        Train train = trainService.getTrainById(booking.getTrainId());
        Passenger passenger = passengerService.getPassengerById(booking.getPassengerId());

        System.out.println("\n" + "=".repeat(50));
        System.out.println("           BOOKING DETAILS");
        System.out.println("=".repeat(50));
        System.out.println("Booking ID    : " + booking.getBookingId());
        System.out.println("Status        : " + booking.getStatus());
        System.out.println("Booking Date  : " + booking.getBookingDate());
        System.out.println("-".repeat(50));
        System.out.println("PASSENGER DETAILS:");
        if (passenger != null) {
            System.out.println("Name          : " + passenger.getName());
            System.out.println("Phone         : " + passenger.getPhone());
            System.out.println("Email         : " + passenger.getEmail());
        }
        System.out.println("-".repeat(50));
        System.out.println("TRAIN DETAILS:");
        if (train != null) {
            System.out.println("Train         : " + train.getTrainName() + " (" + train.getTrainId() + ")");
            System.out.println("Route         : " + train.getSource() + " -> " + train.getDestination());
            System.out.println("Timing        : " + train.getDepartureTime() + " - " + train.getArrivalTime());
        }
        System.out.println("-".repeat(50));
        System.out.println("Seats Booked  : " + booking.getNumSeats());
        System.out.println("Total Fare    : Rs. " + String.format("%.2f", booking.getTotalFare()));
        System.out.println("=".repeat(50));
    }

    private String generateBookingId() {
        return "B" + String.format("%04d", bookings.size() + 1);
    }
}
