
package Reservation;

import Customer.CustomerFile;
import Rooms.RoomFile;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class ReservationFrame extends JFrame {

    private JTextField idField, checkInField, checkOutField;

    private JComboBox<String> customerBox, roomBox;

    private JTable reservationTable;
    private DefaultTableModel tableModel;

    private ArrayList<String[]> reservations;

    public ReservationFrame() {

        setTitle("BYTE & BED - Reservation Management");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load reservation data
        reservations = ReservationFile.loadReservations();

        // Header
        JPanel header = new JPanel(new GridBagLayout());
        header.setBackground(new Color(75, 48, 32));
        header.setPreferredSize(new Dimension(1000, 85));

        JLabel title = new JLabel("BYTE & BED - RESERVATION MANAGEMENT");
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(new Color(255, 244, 226));

        header.add(title);

        // Background image: same image as CustomerFrame
        ImageIcon icon = new ImageIcon("images/customer.jpg");
        Image image = icon.getImage();

        JPanel content = new JPanel(new BorderLayout(10, 15)) {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (icon.getIconWidth() > 0) {
                    g.drawImage(image, 0, 0,
                        getWidth(), getHeight(), this);
                }
                else {
                    g.setColor(new Color(230, 220, 205));
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };

        content.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(2, 3, 15, 10));
        formPanel.setOpaque(false);

        JLabel idLabel = new JLabel("Reservation ID:");
        JLabel customerLabel = new JLabel("Customer:");
        JLabel roomLabel = new JLabel("Room:");

        JLabel checkInLabel = new JLabel("Check-in Date:");
        JLabel checkOutLabel = new JLabel("Check-out Date:");
        JLabel dateFormatLabel = new JLabel("Date Format: YYYY-MM-DD");

        Font labelFont = new Font("Arial", Font.BOLD, 14);

        JLabel[] labels = {
            idLabel, customerLabel, roomLabel,
            checkInLabel, checkOutLabel, dateFormatLabel
        };

        for (JLabel label : labels) {
            label.setFont(labelFont);
            label.setForeground(Color.WHITE);
        }

        idField = new JTextField();

        customerBox = new JComboBox<>();
        roomBox = new JComboBox<>();

        checkInField = new JTextField();
        checkOutField = new JTextField();

        formPanel.add(idLabel);
        formPanel.add(customerLabel);
        formPanel.add(roomLabel);

        formPanel.add(idField);
        formPanel.add(customerBox);
        formPanel.add(roomBox);

        // Date panel
        JPanel datePanel = new JPanel(new GridLayout(2, 3, 15, 10));
        datePanel.setOpaque(false);

        datePanel.add(checkInLabel);
        datePanel.add(checkOutLabel);
        datePanel.add(dateFormatLabel);

        datePanel.add(checkInField);
        datePanel.add(checkOutField);
        datePanel.add(new JLabel(""));

        // Form container
        JPanel completeForm = new JPanel(new BorderLayout(10, 10));
        completeForm.setOpaque(false);

        completeForm.add(formPanel, BorderLayout.NORTH);
        completeForm.add(datePanel, BorderLayout.CENTER);

        // Buttons
        JButton addButton = new JButton("Add Reservation");
        JButton cancelButton = new JButton("Cancel Reservation");
        JButton clearButton = new JButton("Clear Fields");

        JButton[] buttons = {
            addButton, cancelButton, clearButton
        };

        for (JButton button : buttons) {

            button.setFont(new Font("Arial", Font.BOLD, 13));
            button.setBackground(new Color(105, 70, 45));
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);

            button.setBorder(
                BorderFactory.createLineBorder(
                    new Color(214, 173, 104), 2
                )
            );
        }

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 10)
        );

        buttonPanel.setOpaque(false);

        for (JButton button : buttons) {
            buttonPanel.add(button);
        }

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setOpaque(false);

        topPanel.add(completeForm, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Reservation table
        String[] columns = {
            "Reservation ID",
            "Customer ID",
            "Room ID",
            "Check-in",
            "Check-out"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        reservationTable = new JTable(tableModel);

        reservationTable.setFont(new Font("Arial", Font.PLAIN, 14));
        reservationTable.setRowHeight(27);

        reservationTable.setBackground(Color.WHITE);
        reservationTable.setForeground(new Color(75, 48, 32));

        reservationTable.setSelectionBackground(
            new Color(214, 173, 104)
        );

        reservationTable.setSelectionForeground(Color.BLACK);

        reservationTable.getTableHeader().setBackground(
            new Color(75, 48, 32)
        );

        reservationTable.getTableHeader().setForeground(Color.WHITE);

        reservationTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        JScrollPane scrollPane = new JScrollPane(reservationTable);

        // Load customers and rooms into dropdowns
        loadCustomers();
        loadRooms();

        // Load existing reservations into table
        refreshTable();

        // Select a reservation from table
        reservationTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = reservationTable.getSelectedRow();

                if (row >= 0) {

                    idField.setText(
                        tableModel.getValueAt(row, 0).toString()
                    );

                    selectComboItem(
                        customerBox,
                        tableModel.getValueAt(row, 1).toString()
                    );

                    selectComboItem(
                        roomBox,
                        tableModel.getValueAt(row, 2).toString()
                    );

                    checkInField.setText(
                        tableModel.getValueAt(row, 3).toString()
                    );

                    checkOutField.setText(
                        tableModel.getValueAt(row, 4).toString()
                    );
                }
            }
        });

        // Button actions
        addButton.addActionListener(e -> addReservation());

        cancelButton.addActionListener(e -> cancelReservation());

        clearButton.addActionListener(e -> clearFields());

        content.add(topPanel, BorderLayout.NORTH);
        content.add(scrollPane, BorderLayout.CENTER);

        JPanel mainPanel = new JPanel(new BorderLayout());

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);

        setContentPane(mainPanel);

        setVisible(true);
    }

    // Load customers into dropdown
    private void loadCustomers() {

        customerBox.removeAllItems();

        ArrayList<String[]> customers = CustomerFile.loadCustomers();

        for (String[] customer : customers) {

            customerBox.addItem(
                customer[0] + " - " + customer[1]
            );
        }
    }

    // Load rooms into dropdown
    private void loadRooms() {

        roomBox.removeAllItems();

        ArrayList<String[]> rooms = RoomFile.loadRooms();

        for (String[] room : rooms) {

            roomBox.addItem(
                room[0] + " - " + room[1]
            );
        }
    }

    // Add reservation
    private void addReservation() {

        String id = idField.getText().trim();

        if (id.isEmpty() ||
            customerBox.getSelectedItem() == null ||
            roomBox.getSelectedItem() == null ||
            checkInField.getText().trim().isEmpty() ||
            checkOutField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all fields!"
            );

            return;
        }

        String customer = customerBox.getSelectedItem().toString();
        String room = roomBox.getSelectedItem().toString();

        String customerId = customer.split(" - ", 2)[0];
        String roomId = room.split(" - ", 2)[0];

        String checkIn = checkInField.getText().trim();
        String checkOut = checkOutField.getText().trim();

        LocalDate inDate;
        LocalDate outDate;

        // Validate dates
        try {

            inDate = LocalDate.parse(checkIn);
            outDate = LocalDate.parse(checkOut);

            if (!outDate.isAfter(inDate)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Check-out date must be after check-in date!"
                );

                return;
            }
        }
        catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid date! Use YYYY-MM-DD format."
            );

            return;
        }

        // Check duplicate Reservation ID
        for (String[] reservation : reservations) {

            if (reservation[0].equalsIgnoreCase(id)) {

                JOptionPane.showMessageDialog(
                    this, "Reservation ID already exists!"
                );

                return;
            }
        }

        // Check whether the selected room is already booked
        for (String[] reservation : reservations) {

            if (reservation[2].equalsIgnoreCase(roomId)) {

                LocalDate existingIn = LocalDate.parse(reservation[3]);
                LocalDate existingOut = LocalDate.parse(reservation[4]);

                boolean overlap =
                    inDate.isBefore(existingOut) &&
                    outDate.isAfter(existingIn);

                if (overlap) {

                    JOptionPane.showMessageDialog(
                        this,
                        "This room is already booked for these dates!"
                    );

                    return;
                }
            }
        }

        String[] reservation = {
            id, customerId, roomId, checkIn, checkOut
        };

        reservations.add(reservation);

        ReservationFile.saveReservations(reservations);

        refreshTable();
        clearFields();

        JOptionPane.showMessageDialog(
            this, "Reservation added successfully!"
        );
    }

    // Cancel reservation
    private void cancelReservation() {

        int row = reservationTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a reservation first!"
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to cancel this reservation?",
            "Cancel Reservation",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            reservations.remove(row);

            ReservationFile.saveReservations(reservations);

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(
                this, "Reservation cancelled successfully!"
            );
        }
    }

    // Refresh table
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (String[] reservation : reservations) {

            tableModel.addRow(reservation);
        }
    }

    // Select dropdown item by ID
    private void selectComboItem(JComboBox<String> combo, String id) {

        for (int i = 0; i < combo.getItemCount(); i++) {

            String item = combo.getItemAt(i);

            if (item.split(" - ", 2)[0].equalsIgnoreCase(id)) {

                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    // Clear fields
    private void clearFields() {

        idField.setText("");

        if (customerBox.getItemCount() > 0) {
            customerBox.setSelectedIndex(0);
        }

        if (roomBox.getItemCount() > 0) {
            roomBox.setSelectedIndex(0);
        }

        checkInField.setText("");
        checkOutField.setText("");

        reservationTable.clearSelection();
    }
}
