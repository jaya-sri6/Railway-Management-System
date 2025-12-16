package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a ticket booking in the railway system
 */
public class Booking {
    private String bookingId;
    private String passengerId;
    private String trainId;
    private int numSeats;
    private double totalFare;
    private String bookingDate;
    private String status; // CONFIRMED, CANCELLED

    public Booking(String bookingId, String passengerId, String trainId, int numSeats, double totalFare) {
        this.bookingId = bookingId;
        this.passengerId = passengerId;
        this.trainId = trainId;
        this.numSeats = numSeats;
        this.totalFare = totalFare;
        this.bookingDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        this.status = "CONFIRMED";
    }

    // Getters and Setters
    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getPassengerId() { return passengerId; }
    public void setPassengerId(String passengerId) { this.passengerId = passengerId; }

    public String getTrainId() { return trainId; }
    public void setTrainId(String trainId) { this.trainId = trainId; }

    public int getNumSeats() { return numSeats; }
    public void setNumSeats(int numSeats) { this.numSeats = numSeats; }

    public double getTotalFare() { return totalFare; }
    public void setTotalFare(double totalFare) { this.totalFare = totalFare; }

    public String getBookingDate() { return bookingDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void cancelBooking() {
        this.status = "CANCELLED";
    }

    @Override
    public String toString() {
        return String.format("| %-10s | %-10s | %-8s | %-5d | %-10.2f | %-16s | %-10s |",
                bookingId, passengerId, trainId, numSeats, totalFare, bookingDate, status);
    }
}
