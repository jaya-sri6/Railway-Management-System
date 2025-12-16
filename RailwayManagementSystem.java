import models.*;
import services.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main class for Railway Management System
 * Provides menu-driven console interface for all operations
 */
public class RailwayManagementSystem {
    private static TrainService trainService;
    private static PassengerService passengerService;
    private static BookingService bookingService;
    private static Scanner scanner;

    public static void main(String[] args) {
        initializeServices();
        scanner = new Scanner(System.in);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("    WELCOME TO RAILWAY MANAGEMENT SYSTEM");
        System.out.println("=".repeat(60));

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> trainManagementMenu();
                case 2 -> passengerManagementMenu();
                case 3 -> bookingManagementMenu();
                case 4 -> searchTrains();
                case 5 -> {
                    System.out.println("\nThank you for using Railway Management System!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void initializeServices() {
        trainService = new TrainService();
        passengerService = new PassengerService();
        bookingService = new BookingService(trainService, passengerService);
    }

    private static void displayMainMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("           MAIN MENU");
        System.out.println("-".repeat(40));
        System.out.println("1. Train Management");
        System.out.println("2. Passenger Management");
        System.out.println("3. Booking Management");
        System.out.println("4. Search Trains");
        System.out.println("5. Exit");
        System.out.println("-".repeat(40));
    }

    // ==================== TRAIN MANAGEMENT ====================
    private static void trainManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n" + "-".repeat(40));
            System.out.println("       TRAIN MANAGEMENT");
            System.out.println("-".repeat(40));
            System.out.println("1. View All Trains");
            System.out.println("2. Add New Train");
            System.out.println("3. Update Train");
            System.out.println("4. Delete Train");
            System.out.println("5. Back to Main Menu");
            System.out.println("-".repeat(40));

            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1 -> trainService.displayAllTrains();
                case 2 -> addNewTrain();
                case 3 -> updateTrain();
                case 4 -> deleteTrain();
                case 5 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addNewTrain() {
        System.out.println("\n--- Add New Train ---");
        String trainId = trainService.generateTrainId();
        System.out.println("Generated Train ID: " + trainId);

        String name = getStringInput("Enter Train Name: ");
        String source = getStringInput("Enter Source Station: ");
        String destination = getStringInput("Enter Destination Station: ");
        String departure = getStringInput("Enter Departure Time (HH:MM): ");
        String arrival = getStringInput("Enter Arrival Time (HH:MM): ");
        int seats = getIntInput("Enter Total Seats: ");
        double fare = getDoubleInput("Enter Fare Per Seat: ");

        Train train = new Train(trainId, name, source, destination, departure, arrival, seats, fare);
        trainService.addTrain(train);
        System.out.println("Train added successfully! ID: " + trainId);
    }

    private static void updateTrain() {
        System.out.println("\n--- Update Train ---");
        trainService.displayAllTrains();
        String trainId = getStringInput("Enter Train ID to update: ");

        Train train = trainService.getTrainById(trainId);
        if (train == null) {
            System.out.println("Train not found!");
            return;
        }

        System.out.println("Leave blank to keep current value.");
        
        String name = getStringInput("Enter new Train Name [" + train.getTrainName() + "]: ");
        if (!name.isEmpty()) train.setTrainName(name);

        String source = getStringInput("Enter new Source [" + train.getSource() + "]: ");
        if (!source.isEmpty()) train.setSource(source);

        String destination = getStringInput("Enter new Destination [" + train.getDestination() + "]: ");
        if (!destination.isEmpty()) train.setDestination(destination);

        String departure = getStringInput("Enter new Departure Time [" + train.getDepartureTime() + "]: ");
        if (!departure.isEmpty()) train.setDepartureTime(departure);

        String arrival = getStringInput("Enter new Arrival Time [" + train.getArrivalTime() + "]: ");
        if (!arrival.isEmpty()) train.setArrivalTime(arrival);

        System.out.println("Train updated successfully!");
    }

    private static void deleteTrain() {
        System.out.println("\n--- Delete Train ---");
        trainService.displayAllTrains();
        String trainId = getStringInput("Enter Train ID to delete: ");

        if (trainService.deleteTrain(trainId)) {
            System.out.println("Train deleted successfully!");
        } else {
            System.out.println("Train not found!");
        }
    }

    // ==================== PASSENGER MANAGEMENT ====================
    private static void passengerManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n" + "-".repeat(40));
            System.out.println("     PASSENGER MANAGEMENT");
            System.out.println("-".repeat(40));
            System.out.println("1. View All Passengers");
            System.out.println("2. Register New Passenger");
            System.out.println("3. Update Passenger");
            System.out.println("4. Delete Passenger");
            System.out.println("5. View Passenger Bookings");
            System.out.println("6. Back to Main Menu");
            System.out.println("-".repeat(40));

            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1 -> passengerService.displayAllPassengers();
                case 2 -> registerPassenger();
                case 3 -> updatePassenger();
                case 4 -> deletePassenger();
                case 5 -> viewPassengerBookings();
                case 6 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void registerPassenger() {
        System.out.println("\n--- Register New Passenger ---");
        String passengerId = passengerService.generatePassengerId();
        System.out.println("Generated Passenger ID: " + passengerId);

        String name = getStringInput("Enter Name: ");
        int age = getIntInput("Enter Age: ");
        String phone = getStringInput("Enter Phone: ");
        String email = getStringInput("Enter Email: ");

        Passenger passenger = new Passenger(passengerId, name, age, phone, email);
        passengerService.registerPassenger(passenger);
        System.out.println("Passenger registered successfully! ID: " + passengerId);
    }

    private static void updatePassenger() {
        System.out.println("\n--- Update Passenger ---");
        passengerService.displayAllPassengers();
        String passengerId = getStringInput("Enter Passenger ID to update: ");

        Passenger passenger = passengerService.getPassengerById(passengerId);
        if (passenger == null) {
            System.out.println("Passenger not found!");
            return;
        }

        System.out.println("Leave blank to keep current value.");

        String name = getStringInput("Enter new Name [" + passenger.getName() + "]: ");
        if (!name.isEmpty()) passenger.setName(name);

        String phone = getStringInput("Enter new Phone [" + passenger.getPhone() + "]: ");
        if (!phone.isEmpty()) passenger.setPhone(phone);

        String email = getStringInput("Enter new Email [" + passenger.getEmail() + "]: ");
        if (!email.isEmpty()) passenger.setEmail(email);

        System.out.println("Passenger updated successfully!");
    }

    private static void deletePassenger() {
        System.out.println("\n--- Delete Passenger ---");
        passengerService.displayAllPassengers();
        String passengerId = getStringInput("Enter Passenger ID to delete: ");

        if (passengerService.deletePassenger(passengerId)) {
            System.out.println("Passenger deleted successfully!");
        } else {
            System.out.println("Passenger not found!");
        }
    }

    private static void viewPassengerBookings() {
        String passengerId = getStringInput("Enter Passenger ID: ");
        ArrayList<Booking> bookings = bookingService.getBookingsByPassenger(passengerId);

        if (bookings.isEmpty()) {
            System.out.println("No bookings found for this passenger.");
            return;
        }

        System.out.println("\n" + "=".repeat(105));
        System.out.printf("| %-10s | %-10s | %-8s | %-5s | %-10s | %-16s | %-10s |\n",
                "Booking ID", "Passenger", "Train", "Seats", "Total Fare", "Booking Date", "Status");
        System.out.println("=".repeat(105));
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
        System.out.println("=".repeat(105));
    }

    // ==================== BOOKING MANAGEMENT ====================
    private static void bookingManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n" + "-".repeat(40));
            System.out.println("      BOOKING MANAGEMENT");
            System.out.println("-".repeat(40));
            System.out.println("1. View All Bookings");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Booking Details");
            System.out.println("5. Back to Main Menu");
            System.out.println("-".repeat(40));

            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1 -> bookingService.displayAllBookings();
                case 2 -> bookTicket();
                case 3 -> cancelBooking();
                case 4 -> viewBookingDetails();
                case 5 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void bookTicket() {
        System.out.println("\n--- Book Ticket ---");
        
        // Show available trains
        trainService.displayAllTrains();

        String passengerId = getStringInput("Enter your Passenger ID (or 'new' to register): ");
        
        if (passengerId.equalsIgnoreCase("new")) {
            registerPassenger();
            passengerId = passengerService.generatePassengerId();
            passengerId = "P" + String.format("%03d", Integer.parseInt(passengerId.substring(1)) - 1);
        }

        if (!passengerService.passengerExists(passengerId)) {
            System.out.println("Passenger not found! Please register first.");
            return;
        }

        String trainId = getStringInput("Enter Train ID: ");
        if (!trainService.trainExists(trainId)) {
            System.out.println("Train not found!");
            return;
        }

        Train train = trainService.getTrainById(trainId);
        System.out.println("Available Seats: " + train.getAvailableSeats());
        System.out.println("Fare per Seat: Rs. " + train.getFarePerSeat());

        int numSeats = getIntInput("Enter number of seats to book: ");

        Booking booking = bookingService.createBooking(passengerId, trainId, numSeats);
        if (booking != null) {
            System.out.println("\nBooking Successful!");
            bookingService.displayBookingDetails(booking.getBookingId());
        }
    }

    private static void cancelBooking() {
        System.out.println("\n--- Cancel Booking ---");
        bookingService.displayAllBookings();
        
        String bookingId = getStringInput("Enter Booking ID to cancel: ");
        
        if (bookingService.cancelBooking(bookingId)) {
            System.out.println("Booking cancelled successfully! Refund will be processed.");
        }
    }

    private static void viewBookingDetails() {
        String bookingId = getStringInput("Enter Booking ID: ");
        bookingService.displayBookingDetails(bookingId);
    }

    // ==================== SEARCH TRAINS ====================
    private static void searchTrains() {
        System.out.println("\n--- Search Trains ---");
        String source = getStringInput("Enter Source Station: ");
        String destination = getStringInput("Enter Destination Station: ");

        ArrayList<Train> results = trainService.searchTrains(source, destination);

        if (results.isEmpty()) {
            System.out.println("No trains found for this route.");
            return;
        }

        System.out.println("\nTrains found:");
        System.out.println("=".repeat(115));
        System.out.printf("| %-8s | %-20s | %-12s | %-12s | %-8s | %-8s | %-6s | %-10s |\n",
                "Train ID", "Train Name", "Source", "Destination", "Depart", "Arrive", "Seats", "Fare");
        System.out.println("=".repeat(115));
        for (Train train : results) {
            System.out.println(train);
        }
        System.out.println("=".repeat(115));
    }

    // ==================== UTILITY METHODS ====================
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
