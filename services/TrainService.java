package services;

import models.Train;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Service class to manage train operations
 */
public class TrainService {
    private HashMap<String, Train> trains;

    public TrainService() {
        this.trains = new HashMap<>();
        initializeSampleTrains();
    }

    private void initializeSampleTrains() {
        addTrain(new Train("T001", "Rajdhani Express", "Delhi", "Mumbai", "06:00", "14:00", 100, 1500.00));
        addTrain(new Train("T002", "Shatabdi Express", "Delhi", "Jaipur", "07:30", "12:30", 80, 800.00));
        addTrain(new Train("T003", "Duronto Express", "Mumbai", "Kolkata", "20:00", "08:00", 120, 2000.00));
        addTrain(new Train("T004", "Garib Rath", "Chennai", "Bangalore", "22:00", "06:00", 150, 500.00));
        addTrain(new Train("T005", "Vande Bharat", "Delhi", "Varanasi", "06:00", "14:00", 60, 1800.00));
    }

    public void addTrain(Train train) {
        trains.put(train.getTrainId(), train);
    }

    public Train getTrainById(String trainId) {
        return trains.get(trainId);
    }

    public boolean updateTrain(String trainId, Train updatedTrain) {
        if (trains.containsKey(trainId)) {
            trains.put(trainId, updatedTrain);
            return true;
        }
        return false;
    }

    public boolean deleteTrain(String trainId) {
        if (trains.containsKey(trainId)) {
            trains.remove(trainId);
            return true;
        }
        return false;
    }

    public ArrayList<Train> getAllTrains() {
        return new ArrayList<>(trains.values());
    }

    public ArrayList<Train> searchTrains(String source, String destination) {
        ArrayList<Train> result = new ArrayList<>();
        for (Train train : trains.values()) {
            if (train.getSource().equalsIgnoreCase(source) && 
                train.getDestination().equalsIgnoreCase(destination)) {
                result.add(train);
            }
        }
        return result;
    }

    public boolean trainExists(String trainId) {
        return trains.containsKey(trainId);
    }

    public void displayAllTrains() {
        System.out.println("\n" + "=".repeat(115));
        System.out.printf("| %-8s | %-20s | %-12s | %-12s | %-8s | %-8s | %-6s | %-10s |\n",
                "Train ID", "Train Name", "Source", "Destination", "Depart", "Arrive", "Seats", "Fare");
        System.out.println("=".repeat(115));
        for (Train train : trains.values()) {
            System.out.println(train);
        }
        System.out.println("=".repeat(115));
    }

    public String generateTrainId() {
        return "T" + String.format("%03d", trains.size() + 1);
    }
}
