package gui;

import models.Train;
import services.TrainService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel for Train Management operations
 */
public class TrainPanel extends JPanel {
    private TrainService trainService;
    private JTable trainTable;
    private DefaultTableModel tableModel;

    private JTextField txtTrainId, txtTrainName, txtSource, txtDestination;
    private JTextField txtDeparture, txtArrival, txtSeats, txtFare;

    public TrainPanel(TrainService trainService) {
        this.trainService = trainService;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(createFormPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        refreshTable();
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Train Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 1
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Train ID:"), gbc);
        gbc.gridx = 1;
        txtTrainId = new JTextField(10);
        txtTrainId.setEditable(false);
        panel.add(txtTrainId, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Train Name:"), gbc);
        gbc.gridx = 3;
        txtTrainName = new JTextField(15);
        panel.add(txtTrainName, gbc);

        gbc.gridx = 4;
        panel.add(new JLabel("Total Seats:"), gbc);
        gbc.gridx = 5;
        txtSeats = new JTextField(8);
        panel.add(txtSeats, gbc);

        // Row 2
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Source:"), gbc);
        gbc.gridx = 1;
        txtSource = new JTextField(10);
        panel.add(txtSource, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Destination:"), gbc);
        gbc.gridx = 3;
        txtDestination = new JTextField(15);
        panel.add(txtDestination, gbc);

        gbc.gridx = 4;
        panel.add(new JLabel("Fare (₹):"), gbc);
        gbc.gridx = 5;
        txtFare = new JTextField(8);
        panel.add(txtFare, gbc);

        // Row 3
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Departure:"), gbc);
        gbc.gridx = 1;
        txtDeparture = new JTextField(10);
        panel.add(txtDeparture, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Arrival:"), gbc);
        gbc.gridx = 3;
        txtArrival = new JTextField(15);
        panel.add(txtArrival, gbc);

        return panel;
    }

    private JScrollPane createTablePanel() {
        String[] columns = {"Train ID", "Name", "Source", "Destination", "Departure", "Arrival", "Seats", "Fare"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        trainTable = new JTable(tableModel);
        trainTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        trainTable.setRowHeight(25);
        trainTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        trainTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = trainTable.getSelectedRow();
                if (row >= 0) {
                    populateForm(row);
                }
            }
        });

        return new JScrollPane(trainTable);
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btnAdd = new JButton("Add Train");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");
        JButton btnRefresh = new JButton("Refresh");

        styleButton(btnAdd, new Color(46, 204, 113));
        styleButton(btnUpdate, new Color(52, 152, 219));
        styleButton(btnDelete, new Color(231, 76, 60));
        styleButton(btnClear, new Color(149, 165, 166));
        styleButton(btnRefresh, new Color(155, 89, 182));

        btnAdd.addActionListener(e -> addTrain());
        btnUpdate.addActionListener(e -> updateTrain());
        btnDelete.addActionListener(e -> deleteTrain());
        btnClear.addActionListener(e -> clearForm());
        btnRefresh.addActionListener(e -> refreshTable());

        panel.add(btnAdd);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnClear);
        panel.add(btnRefresh);

        return panel;
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(100, 35));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
    }

    private void addTrain() {
        try {
            String trainId = trainService.generateTrainId();
            String name = txtTrainName.getText().trim();
            String source = txtSource.getText().trim();
            String destination = txtDestination.getText().trim();
            String departure = txtDeparture.getText().trim();
            String arrival = txtArrival.getText().trim();
            int seats = Integer.parseInt(txtSeats.getText().trim());
            double fare = Double.parseDouble(txtFare.getText().trim());

            if (name.isEmpty() || source.isEmpty() || destination.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Train train = new Train(trainId, name, source, destination, departure, arrival, seats, fare);
            trainService.addTrain(train);
            refreshTable();
            clearForm();
            JOptionPane.showMessageDialog(this, "Train added successfully! ID: " + trainId, "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateTrain() {
        String trainId = txtTrainId.getText().trim();
        if (trainId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a train to update!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Train train = trainService.getTrainById(trainId);
        if (train != null) {
            try {
                train.setTrainName(txtTrainName.getText().trim());
                train.setSource(txtSource.getText().trim());
                train.setDestination(txtDestination.getText().trim());
                train.setDepartureTime(txtDeparture.getText().trim());
                train.setArrivalTime(txtArrival.getText().trim());
                train.setTotalSeats(Integer.parseInt(txtSeats.getText().trim()));
                train.setFarePerSeat(Double.parseDouble(txtFare.getText().trim()));

                refreshTable();
                clearForm();
                JOptionPane.showMessageDialog(this, "Train updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid number format!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteTrain() {
        String trainId = txtTrainId.getText().trim();
        if (trainId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a train to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this train?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (trainService.deleteTrain(trainId)) {
                refreshTable();
                clearForm();
                JOptionPane.showMessageDialog(this, "Train deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void populateForm(int row) {
        txtTrainId.setText(tableModel.getValueAt(row, 0).toString());
        txtTrainName.setText(tableModel.getValueAt(row, 1).toString());
        txtSource.setText(tableModel.getValueAt(row, 2).toString());
        txtDestination.setText(tableModel.getValueAt(row, 3).toString());
        txtDeparture.setText(tableModel.getValueAt(row, 4).toString());
        txtArrival.setText(tableModel.getValueAt(row, 5).toString());
        txtSeats.setText(tableModel.getValueAt(row, 6).toString());
        txtFare.setText(tableModel.getValueAt(row, 7).toString());
    }

    private void clearForm() {
        txtTrainId.setText("");
        txtTrainName.setText("");
        txtSource.setText("");
        txtDestination.setText("");
        txtDeparture.setText("");
        txtArrival.setText("");
        txtSeats.setText("");
        txtFare.setText("");
        trainTable.clearSelection();
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        ArrayList<Train> trains = trainService.getAllTrains();
        for (Train train : trains) {
            tableModel.addRow(new Object[]{
                train.getTrainId(),
                train.getTrainName(),
                train.getSource(),
                train.getDestination(),
                train.getDepartureTime(),
                train.getArrivalTime(),
                train.getAvailableSeats(),
                train.getFarePerSeat()
            });
        }
    }
}
