package gui;

import models.*;
import services.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel for Booking Management operations
 */
public class BookingPanel extends JPanel {
    private BookingService bookingService;
    private TrainService trainService;
    private PassengerService passengerService;

    private JTable bookingTable;
    private DefaultTableModel tableModel;

    private JComboBox<String> cmbPassenger, cmbTrain;
    private JTextField txtSeats, txtFare;
    private JLabel lblAvailableSeats;

    public BookingPanel(BookingService bookingService, TrainService trainService, PassengerService passengerService) {
        this.bookingService = bookingService;
        this.trainService = trainService;
        this.passengerService = passengerService;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(createBookingFormPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        refreshAll();
    }

    private JPanel createBookingFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Book Ticket"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 1
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Select Passenger:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        cmbPassenger = new JComboBox<>();
        panel.add(cmbPassenger, gbc);

        gbc.gridx = 3; gbc.gridwidth = 1;
        panel.add(new JLabel("Select Train:"), gbc);
        gbc.gridx = 4; gbc.gridwidth = 2;
        cmbTrain = new JComboBox<>();
        cmbTrain.addActionListener(e -> updateTrainInfo());
        panel.add(cmbTrain, gbc);

        // Row 2
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(new JLabel("Number of Seats:"), gbc);
        gbc.gridx = 1;
        txtSeats = new JTextField(8);
        txtSeats.addActionListener(e -> calculateFare());
        panel.add(txtSeats, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Available:"), gbc);
        gbc.gridx = 3;
        lblAvailableSeats = new JLabel("0");
        lblAvailableSeats.setFont(new Font("Arial", Font.BOLD, 14));
        lblAvailableSeats.setForeground(new Color(46, 204, 113));
        panel.add(lblAvailableSeats, gbc);

        gbc.gridx = 4;
        panel.add(new JLabel("Total Fare (₹):"), gbc);
        gbc.gridx = 5;
        txtFare = new JTextField(10);
        txtFare.setEditable(false);
        txtFare.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(txtFare, gbc);

        // Calculate button
        gbc.gridx = 6; gbc.gridy = 1;
        JButton btnCalc = new JButton("Calculate");
        btnCalc.addActionListener(e -> calculateFare());
        panel.add(btnCalc, gbc);

        return panel;
    }

    private JScrollPane createTablePanel() {
        String[] columns = {"Booking ID", "Passenger", "Train", "Seats", "Total Fare", "Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookingTable = new JTable(tableModel);
        bookingTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookingTable.setRowHeight(25);
        bookingTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        return new JScrollPane(bookingTable);
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btnBook = new JButton("Book Ticket");
        JButton btnCancel = new JButton("Cancel Booking");
        JButton btnViewDetails = new JButton("View Details");
        JButton btnRefresh = new JButton("Refresh");

        styleButton(btnBook, new Color(46, 204, 113));
        styleButton(btnCancel, new Color(231, 76, 60));
        styleButton(btnViewDetails, new Color(52, 152, 219));
        styleButton(btnRefresh, new Color(155, 89, 182));

        btnBook.addActionListener(e -> bookTicket());
        btnCancel.addActionListener(e -> cancelBooking());
        btnViewDetails.addActionListener(e -> viewBookingDetails());
        btnRefresh.addActionListener(e -> refreshAll());

        panel.add(btnBook);
        panel.add(btnCancel);
        panel.add(btnViewDetails);
        panel.add(btnRefresh);

        return panel;
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(120, 35));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
    }

    private void updateTrainInfo() {
        String selected = (String) cmbTrain.getSelectedItem();
        if (selected != null && selected.contains(" - ")) {
            String trainId = selected.split(" - ")[0];
            Train train = trainService.getTrainById(trainId);
            if (train != null) {
                lblAvailableSeats.setText(String.valueOf(train.getAvailableSeats()));
                calculateFare();
            }
        }
    }

    private void calculateFare() {
        try {
            String selected = (String) cmbTrain.getSelectedItem();
            if (selected != null && selected.contains(" - ")) {
                String trainId = selected.split(" - ")[0];
                Train train = trainService.getTrainById(trainId);
                int seats = Integer.parseInt(txtSeats.getText().trim());
                if (train != null && seats > 0) {
                    double total = train.getFarePerSeat() * seats;
                    txtFare.setText(String.format("%.2f", total));
                }
            }
        } catch (NumberFormatException e) {
            txtFare.setText("");
        }
    }

    private void bookTicket() {
        try {
            String passengerSelection = (String) cmbPassenger.getSelectedItem();
            String trainSelection = (String) cmbTrain.getSelectedItem();

            if (passengerSelection == null || trainSelection == null) {
                JOptionPane.showMessageDialog(this, "Please select passenger and train!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String passengerId = passengerSelection.split(" - ")[0];
            String trainId = trainSelection.split(" - ")[0];
            int seats = Integer.parseInt(txtSeats.getText().trim());

            if (seats <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter valid number of seats!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Booking booking = bookingService.createBooking(passengerId, trainId, seats);
            if (booking != null) {
                refreshAll();
                txtSeats.setText("");
                txtFare.setText("");
                showBookingConfirmation(booking);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid number of seats!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showBookingConfirmation(Booking booking) {
        Train train = trainService.getTrainById(booking.getTrainId());
        Passenger passenger = passengerService.getPassengerById(booking.getPassengerId());

        String message = String.format(
            "Booking Confirmed!\n\n" +
            "Booking ID: %s\n" +
            "Passenger: %s\n" +
            "Train: %s\n" +
            "Route: %s → %s\n" +
            "Seats: %d\n" +
            "Total Fare: ₹%.2f\n" +
            "Date: %s",
            booking.getBookingId(),
            passenger != null ? passenger.getName() : booking.getPassengerId(),
            train != null ? train.getTrainName() : booking.getTrainId(),
            train != null ? train.getSource() : "",
            train != null ? train.getDestination() : "",
            booking.getNumSeats(),
            booking.getTotalFare(),
            booking.getBookingDate()
        );

        JOptionPane.showMessageDialog(this, message, "Booking Successful", JOptionPane.INFORMATION_MESSAGE);
    }

    private void cancelBooking() {
        int row = bookingTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a booking to cancel!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String bookingId = tableModel.getValueAt(row, 0).toString();
        String status = tableModel.getValueAt(row, 6).toString();

        if (status.equals("CANCELLED")) {
            JOptionPane.showMessageDialog(this, "This booking is already cancelled!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this booking?", "Confirm Cancel", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (bookingService.cancelBooking(bookingId)) {
                refreshAll();
                JOptionPane.showMessageDialog(this, "Booking cancelled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void viewBookingDetails() {
        int row = bookingTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a booking to view!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String bookingId = tableModel.getValueAt(row, 0).toString();
        Booking booking = bookingService.getBookingById(bookingId);
        Train train = trainService.getTrainById(booking.getTrainId());
        Passenger passenger = passengerService.getPassengerById(booking.getPassengerId());

        String details = String.format(
            "═══════════ BOOKING DETAILS ═══════════\n\n" +
            "Booking ID: %s\n" +
            "Status: %s\n" +
            "Booking Date: %s\n\n" +
            "──────── PASSENGER ────────\n" +
            "ID: %s\n" +
            "Name: %s\n" +
            "Phone: %s\n" +
            "Email: %s\n\n" +
            "──────── TRAIN ────────\n" +
            "ID: %s\n" +
            "Name: %s\n" +
            "Route: %s → %s\n" +
            "Time: %s - %s\n\n" +
            "──────── FARE ────────\n" +
            "Seats: %d\n" +
            "Total Fare: ₹%.2f",
            booking.getBookingId(),
            booking.getStatus(),
            booking.getBookingDate(),
            passenger != null ? passenger.getPassengerId() : "N/A",
            passenger != null ? passenger.getName() : "N/A",
            passenger != null ? passenger.getPhone() : "N/A",
            passenger != null ? passenger.getEmail() : "N/A",
            train != null ? train.getTrainId() : "N/A",
            train != null ? train.getTrainName() : "N/A",
            train != null ? train.getSource() : "N/A",
            train != null ? train.getDestination() : "N/A",
            train != null ? train.getDepartureTime() : "N/A",
            train != null ? train.getArrivalTime() : "N/A",
            booking.getNumSeats(),
            booking.getTotalFare()
        );

        JTextArea textArea = new JTextArea(details);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 350));
        JOptionPane.showMessageDialog(this, scrollPane, "Booking Details", JOptionPane.INFORMATION_MESSAGE);
    }

    public void refreshAll() {
        refreshPassengerCombo();
        refreshTrainCombo();
        refreshTable();
    }

    private void refreshPassengerCombo() {
        cmbPassenger.removeAllItems();
        ArrayList<Passenger> passengers = passengerService.getAllPassengers();
        for (Passenger p : passengers) {
            cmbPassenger.addItem(p.getPassengerId() + " - " + p.getName());
        }
    }

    private void refreshTrainCombo() {
        cmbTrain.removeAllItems();
        ArrayList<Train> trains = trainService.getAllTrains();
        for (Train t : trains) {
            cmbTrain.addItem(t.getTrainId() + " - " + t.getTrainName() + " (" + t.getSource() + "→" + t.getDestination() + ")");
        }
        updateTrainInfo();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        ArrayList<Booking> bookings = bookingService.getAllBookings();
        for (Booking b : bookings) {
            tableModel.addRow(new Object[]{
                b.getBookingId(),
                b.getPassengerId(),
                b.getTrainId(),
                b.getNumSeats(),
                String.format("%.2f", b.getTotalFare()),
                b.getBookingDate(),
                b.getStatus()
            });
        }
    }
}
