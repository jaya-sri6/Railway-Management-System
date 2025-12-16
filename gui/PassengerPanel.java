package gui;

import models.Passenger;
import services.PassengerService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel for Passenger Management operations
 */
public class PassengerPanel extends JPanel {
    private PassengerService passengerService;
    private JTable passengerTable;
    private DefaultTableModel tableModel;

    private JTextField txtPassengerId, txtName, txtAge, txtPhone, txtEmail;

    public PassengerPanel(PassengerService passengerService) {
        this.passengerService = passengerService;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(createFormPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        refreshTable();
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Passenger Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 1
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Passenger ID:"), gbc);
        gbc.gridx = 1;
        txtPassengerId = new JTextField(10);
        txtPassengerId.setEditable(false);
        panel.add(txtPassengerId, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 3;
        txtName = new JTextField(15);
        panel.add(txtName, gbc);

        gbc.gridx = 4;
        panel.add(new JLabel("Age:"), gbc);
        gbc.gridx = 5;
        txtAge = new JTextField(8);
        panel.add(txtAge, gbc);

        // Row 2
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        txtPhone = new JTextField(10);
        panel.add(txtPhone, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 3; gbc.gridwidth = 3;
        txtEmail = new JTextField(25);
        panel.add(txtEmail, gbc);

        return panel;
    }

    private JScrollPane createTablePanel() {
        String[] columns = {"Passenger ID", "Name", "Age", "Phone", "Email"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        passengerTable = new JTable(tableModel);
        passengerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        passengerTable.setRowHeight(25);
        passengerTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        passengerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = passengerTable.getSelectedRow();
                if (row >= 0) {
                    populateForm(row);
                }
            }
        });

        return new JScrollPane(passengerTable);
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btnRegister = new JButton("Register");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");
        JButton btnRefresh = new JButton("Refresh");

        styleButton(btnRegister, new Color(46, 204, 113));
        styleButton(btnUpdate, new Color(52, 152, 219));
        styleButton(btnDelete, new Color(231, 76, 60));
        styleButton(btnClear, new Color(149, 165, 166));
        styleButton(btnRefresh, new Color(155, 89, 182));

        btnRegister.addActionListener(e -> registerPassenger());
        btnUpdate.addActionListener(e -> updatePassenger());
        btnDelete.addActionListener(e -> deletePassenger());
        btnClear.addActionListener(e -> clearForm());
        btnRefresh.addActionListener(e -> refreshTable());

        panel.add(btnRegister);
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

    private void registerPassenger() {
        try {
            String passengerId = passengerService.generatePassengerId();
            String name = txtName.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());
            String phone = txtPhone.getText().trim();
            String email = txtEmail.getText().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Passenger passenger = new Passenger(passengerId, name, age, phone, email);
            passengerService.registerPassenger(passenger);
            refreshTable();
            clearForm();
            JOptionPane.showMessageDialog(this, "Passenger registered! ID: " + passengerId, "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid age format!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updatePassenger() {
        String passengerId = txtPassengerId.getText().trim();
        if (passengerId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a passenger to update!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Passenger passenger = passengerService.getPassengerById(passengerId);
        if (passenger != null) {
            try {
                passenger.setName(txtName.getText().trim());
                passenger.setAge(Integer.parseInt(txtAge.getText().trim()));
                passenger.setPhone(txtPhone.getText().trim());
                passenger.setEmail(txtEmail.getText().trim());

                refreshTable();
                clearForm();
                JOptionPane.showMessageDialog(this, "Passenger updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid age format!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deletePassenger() {
        String passengerId = txtPassengerId.getText().trim();
        if (passengerId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a passenger to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this passenger?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (passengerService.deletePassenger(passengerId)) {
                refreshTable();
                clearForm();
                JOptionPane.showMessageDialog(this, "Passenger deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void populateForm(int row) {
        txtPassengerId.setText(tableModel.getValueAt(row, 0).toString());
        txtName.setText(tableModel.getValueAt(row, 1).toString());
        txtAge.setText(tableModel.getValueAt(row, 2).toString());
        txtPhone.setText(tableModel.getValueAt(row, 3).toString());
        txtEmail.setText(tableModel.getValueAt(row, 4).toString());
    }

    private void clearForm() {
        txtPassengerId.setText("");
        txtName.setText("");
        txtAge.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        passengerTable.clearSelection();
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        ArrayList<Passenger> passengers = passengerService.getAllPassengers();
        for (Passenger p : passengers) {
            tableModel.addRow(new Object[]{
                p.getPassengerId(),
                p.getName(),
                p.getAge(),
                p.getPhone(),
                p.getEmail()
            });
        }
    }
}
