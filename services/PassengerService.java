package services;

import models.Passenger;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Service class to manage passenger operations
 */
public class PassengerService {
    private HashMap<String, Passenger> passengers;

    public PassengerService() {
        this.passengers = new HashMap<>();
    }

    public void registerPassenger(Passenger passenger) {
        passengers.put(passenger.getPassengerId(), passenger);
    }

    public Passenger getPassengerById(String passengerId) {
        return passengers.get(passengerId);
    }

    public boolean updatePassenger(String passengerId, Passenger updatedPassenger) {
        if (passengers.containsKey(passengerId)) {
            passengers.put(passengerId, updatedPassenger);
            return true;
        }
        return false;
    }

    public boolean deletePassenger(String passengerId) {
        if (passengers.containsKey(passengerId)) {
            passengers.remove(passengerId);
            return true;
        }
        return false;
    }

    public ArrayList<Passenger> getAllPassengers() {
        return new ArrayList<>(passengers.values());
    }

    public boolean passengerExists(String passengerId) {
        return passengers.containsKey(passengerId);
    }

    public void displayAllPassengers() {
        if (passengers.isEmpty()) {
            System.out.println("\nNo passengers registered yet.");
            return;
        }
        System.out.println("\n" + "=".repeat(95));
        System.out.printf("| %-10s | %-20s | %-4s | %-12s | %-25s |\n",
                "ID", "Name", "Age", "Phone", "Email");
        System.out.println("=".repeat(95));
        for (Passenger passenger : passengers.values()) {
            System.out.println(passenger);
        }
        System.out.println("=".repeat(95));
    }

    public String generatePassengerId() {
        return "P" + String.format("%03d", passengers.size() + 1);
    }
}
