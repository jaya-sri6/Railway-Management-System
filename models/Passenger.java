package models;

import java.util.ArrayList;

/**
 * Represents a passenger in the railway system
 */
public class Passenger {
    private String passengerId;
    private String name;
    private int age;
    private String phone;
    private String email;
    private ArrayList<String> bookingHistory;

    public Passenger(String passengerId, String name, int age, String phone, String email) {
        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.email = email;
        this.bookingHistory = new ArrayList<>();
    }

    // Getters and Setters
    public String getPassengerId() { return passengerId; }
    public void setPassengerId(String passengerId) { this.passengerId = passengerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public ArrayList<String> getBookingHistory() { return bookingHistory; }

    public void addBooking(String bookingId) {
        bookingHistory.add(bookingId);
    }

    public void removeBooking(String bookingId) {
        bookingHistory.remove(bookingId);
    }

    @Override
    public String toString() {
        return String.format("| %-10s | %-20s | %-4d | %-12s | %-25s |",
                passengerId, name, age, phone, email);
    }
}
