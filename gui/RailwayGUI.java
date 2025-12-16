package gui;

import services.*;
import javax.swing.*;
import java.awt.*;

/**
 * Main GUI frame for Railway Management System
 */
public class RailwayGUI extends JFrame {
    private TrainService trainService;
    private PassengerService passengerService;
    private BookingService bookingService;

    private TrainPanel trainPanel;
    private PassengerPanel passengerPanel;
    private BookingPanel bookingPanel;
    private SearchPanel searchPanel;

    public RailwayGUI() {
        initializeServices();
        initializeUI();
    }

    private void initializeServices() {
        trainService = new TrainService();
        passengerService = new PassengerService();
        bookingService = new BookingService(trainService, passengerService);
    }

    private void initializeUI() {
        setTitle("Railway Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // Create header panel
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));

        // Initialize panels
        trainPanel = new TrainPanel(trainService);
        passengerPanel = new PassengerPanel(passengerService);
        bookingPanel = new BookingPanel(bookingService, trainService, passengerService);
        searchPanel = new SearchPanel(trainService);

        // Add tabs
        tabbedPane.addTab("🚂 Trains", trainPanel);
        tabbedPane.addTab("👤 Passengers", passengerPanel);
        tabbedPane.addTab("🎫 Bookings", bookingPanel);
        tabbedPane.addTab("🔍 Search", searchPanel);

        // Refresh data when tab changes
        tabbedPane.addChangeListener(e -> {
            int index = tabbedPane.getSelectedIndex();
            switch (index) {
                case 0 -> trainPanel.refreshTable();
                case 1 -> passengerPanel.refreshTable();
                case 2 -> bookingPanel.refreshAll();
                case 3 -> searchPanel.clearResults();
            }
        });

        add(tabbedPane, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel("Railway Management System © 2024", SwingConstants.CENTER);
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(41, 128, 185));
        panel.setPreferredSize(new Dimension(0, 60));

        JLabel titleLabel = new JLabel("🚆 Railway Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        panel.add(titleLabel);

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new RailwayGUI().setVisible(true);
        });
    }
}
