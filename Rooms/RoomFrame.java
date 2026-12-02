
package Rooms;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class RoomFrame extends JFrame {

    private JTextField idField, typeField, priceField;

    private JTable roomTable;
    private DefaultTableModel tableModel;

    private ArrayList<String[]> rooms;

    public RoomFrame() {

        setTitle("BYTE & BED - Room Management");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load existing room information
        rooms = RoomFile.loadRooms();

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(75, 48, 32));
        header.setPreferredSize(new Dimension(1000, 85));
        header.setLayout(new GridBagLayout());

        JLabel title = new JLabel("BYTE & BED - ROOM MANAGEMENT");
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setForeground(new Color(255, 244, 226));

        header.add(title);

        // Background image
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

        JLabel idLabel = new JLabel("Room ID:");
        JLabel typeLabel = new JLabel("Room Type:");
        JLabel priceLabel = new JLabel("Price Per Night:");

        Font labelFont = new Font("Arial", Font.BOLD, 15);

        idLabel.setFont(labelFont);
        typeLabel.setFont(labelFont);
        priceLabel.setFont(labelFont);

        idLabel.setForeground(Color.WHITE);
        typeLabel.setForeground(Color.WHITE);
        priceLabel.setForeground(Color.WHITE);

        idField = new JTextField();
        typeField = new JTextField();
        priceField = new JTextField();

        formPanel.add(idLabel);
        formPanel.add(typeLabel);
        formPanel.add(priceLabel);

        formPanel.add(idField);
        formPanel.add(typeField);
        formPanel.add(priceField);

        // Buttons
        JButton addButton = new JButton("Add Room");
        JButton updateButton = new JButton("Update Room");
        JButton deleteButton = new JButton("Delete Room");
        JButton clearButton = new JButton("Clear Fields");

        JButton[] buttons = {
            addButton, updateButton, deleteButton, clearButton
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

        // Top section
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setOpaque(false);

        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Room table
        String[] columns = {
            "Room ID", "Room Type", "Price Per Night"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        roomTable = new JTable(tableModel);

        roomTable.setFont(new Font("Arial", Font.PLAIN, 14));
        roomTable.setRowHeight(27);

        roomTable.setBackground(Color.WHITE);
        roomTable.setForeground(new Color(75, 48, 32));

        roomTable.setSelectionBackground(
            new Color(214, 173, 104)
        );

        roomTable.setSelectionForeground(Color.BLACK);

        roomTable.getTableHeader().setBackground(
            new Color(75, 48, 32)
        );

        roomTable.getTableHeader().setForeground(Color.WHITE);

        roomTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        JScrollPane scrollPane = new JScrollPane(roomTable);

        // Table remains readable over the background
        scrollPane.setPreferredSize(new Dimension(900, 320));

        content.add(topPanel, BorderLayout.NORTH);
        content.add(scrollPane, BorderLayout.CENTER);

        // Load existing data into table
        refreshTable();

        // Select a row to edit or delete
        roomTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = roomTable.getSelectedRow();

                if (row >= 0) {

                    idField.setText(
                        tableModel.getValueAt(row, 0).toString()
                    );

                    typeField.setText(
                        tableModel.getValueAt(row, 1).toString()
                    );

                    priceField.setText(
                        tableModel.getValueAt(row, 2).toString()
                    );
                }
            }
        });

        // Add Room
        addButton.addActionListener(e -> addRoom());

        // Update Room
        updateButton.addActionListener(e -> updateRoom());

        // Delete Room
        deleteButton.addActionListener(e -> deleteRoom());

        // Clear Fields
        clearButton.addActionListener(e -> clearFields());

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);

        setContentPane(mainPanel);

        setVisible(true);
    }

    // Add room
    private void addRoom() {

        String id = idField.getText().trim();
        String type = typeField.getText().trim();
        String price = priceField.getText().trim();

        if (id.isEmpty() || type.isEmpty() || price.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all fields!"
            );

            return;
        }

        try {
            double amount = Double.parseDouble(price);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Price must be greater than zero!"
                );
                return;
            }
        }
        catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid price!"
            );

            return;
        }

        // Check duplicate Room ID
        for (String[] room : rooms) {

            if (room[0].equalsIgnoreCase(id)) {

                JOptionPane.showMessageDialog(
                    this, "This Room ID already exists!"
                );

                return;
            }
        }

        String[] room = {id, type, price};

        rooms.add(room);

        RoomFile.saveRooms(rooms);

        refreshTable();
        clearFields();

        JOptionPane.showMessageDialog(
            this, "Room added successfully!"
        );
    }

    // Update room
    private void updateRoom() {

        int row = roomTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a room from the table!"
            );

            return;
        }

        String id = idField.getText().trim();
        String type = typeField.getText().trim();
        String price = priceField.getText().trim();

        if (id.isEmpty() || type.isEmpty() || price.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all fields!"
            );

            return;
        }

        try {
            double amount = Double.parseDouble(price);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Price must be greater than zero!"
                );
                return;
            }
        }
        catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid price!"
            );

            return;
        }

        // Check duplicate ID except current room
        for (int i = 0; i < rooms.size(); i++) {

            if (i != row &&
                rooms.get(i)[0].equalsIgnoreCase(id)) {

                JOptionPane.showMessageDialog(
                    this, "This Room ID already exists!"
                );

                return;
            }
        }

        rooms.set(row, new String[]{id, type, price});

        RoomFile.saveRooms(rooms);

        refreshTable();
        clearFields();

        JOptionPane.showMessageDialog(
            this, "Room updated successfully!"
        );
    }

    // Delete room
    private void deleteRoom() {

        int row = roomTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a room first!"
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this room?",
            "Delete Room",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            rooms.remove(row);

            RoomFile.saveRooms(rooms);

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(
                this, "Room deleted successfully!"
            );
        }
    }

    // Refresh table
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (String[] room : rooms) {
            tableModel.addRow(room);
        }
    }

    // Clear fields
    private void clearFields() {

        idField.setText("");
        typeField.setText("");
        priceField.setText("");

        roomTable.clearSelection();
    }
}
