package gui;

import models.Train;
import services.TrainService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel for searching trains by route
 */
public class SearchPanel extends JPanel {
    private TrainService trainService;
    private JTable resultTable;
    private DefaultTableModel tableModel;
    private JTextField txtSource, txtDestination;
    private JLabel lblResultCount;

    public SearchPanel(TrainService trainService) {
        this.trainService = trainService;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(createSearchFormPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
    }

    private JPanel createSearchFormPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        formPanel.setBorder(BorderFactory.createTitledBorder("Search Trains by Route"));

        formPanel.add(new JLabel("From:"));
        txtSource = new JTextField(15);
        formPanel.add(txtSource);

        formPanel.add(new JLabel("To:"));
        txtDestination = new JTextField(15);
        formPanel.add(txtDestination);

        JButton btnSearch = new JButton("🔍 Search");
        btnSearch.setBackground(new Color(52, 152, 219));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 14));
        btnSearch.setPreferredSize(new Dimension(120, 35));
        btnSearch.addActionListener(e -> searchTrains());
        formPanel.add(btnSearch);

        JButton btnClear = new JButton("Clear");
        btnClear.setBackground(new Color(149, 165, 166));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        btnClear.setPreferredSize(new Dimension(100, 35));
        btnClear.addActionListener(e -> clearResults());
        formPanel.add(btnClear);

        JButton btnShowAll = new JButton("Show All");
        btnShowAll.setBackground(new Color(155, 89, 182));
        btnShowAll.setForeground(Color.WHITE);
        btnShowAll.setFont(new Font("Arial", Font.BOLD, 14));
        btnShowAll.setPreferredSize(new Dimension(100, 35));
        btnShowAll.addActionListener(e -> showAllTrains());
        formPanel.add(btnShowAll);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Result count label
        JPanel resultPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblResultCount = new JLabel("Enter source and destination to search trains");
        lblResultCount.setFont(new Font("Arial", Font.ITALIC, 12));
        resultPanel.add(lblResultCount);
        mainPanel.add(resultPanel, BorderLayout.SOUTH);

        return mainPanel;
    }

    private JScrollPane createTablePanel() {
        String[] columns = {"Train ID", "Train Name", "Source", "Destination", "Departure", "Arrival", "Available Seats", "Fare (₹)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        resultTable = new JTable(tableModel);
        resultTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        resultTable.setRowHeight(30);
        resultTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        resultTable.setFont(new Font("Arial", Font.PLAIN, 12));

        return new JScrollPane(resultTable);
    }

    private void searchTrains() {
        String source = txtSource.getText().trim();
        String destination = txtDestination.getText().trim();

        if (source.isEmpty() || destination.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both source and destination!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        ArrayList<Train> results = trainService.searchTrains(source, destination);
        displayResults(results);

        if (results.isEmpty()) {
            lblResultCount.setText("No trains found for route: " + source + " → " + destination);
            lblResultCount.setForeground(new Color(231, 76, 60));
        } else {
            lblResultCount.setText("Found " + results.size() + " train(s) for route: " + source + " → " + destination);
            lblResultCount.setForeground(new Color(46, 204, 113));
        }
    }

    private void showAllTrains() {
        ArrayList<Train> allTrains = trainService.getAllTrains();
        displayResults(allTrains);
        lblResultCount.setText("Showing all " + allTrains.size() + " trains");
        lblResultCount.setForeground(new Color(52, 152, 219));
        txtSource.setText("");
        txtDestination.setText("");
    }

    private void displayResults(ArrayList<Train> trains) {
        tableModel.setRowCount(0);
        for (Train train : trains) {
            tableModel.addRow(new Object[]{
                train.getTrainId(),
                train.getTrainName(),
                train.getSource(),
                train.getDestination(),
                train.getDepartureTime(),
                train.getArrivalTime(),
                train.getAvailableSeats(),
                String.format("%.2f", train.getFarePerSeat())
            });
        }
    }

    public void clearResults() {
        tableModel.setRowCount(0);
        txtSource.setText("");
        txtDestination.setText("");
        lblResultCount.setText("Enter source and destination to search trains");
        lblResultCount.setForeground(Color.DARK_GRAY);
    }
}
