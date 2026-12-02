
package Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class CustomerFrame extends JFrame {

    public CustomerFrame() {

        // WINDOW SETTINGS
        setTitle("BYTE & BED - Manage Customers");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(75, 48, 32));
        header.setPreferredSize(new Dimension(800, 85));
        header.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JLabel hotelName = new JLabel("BYTE & BED");
        hotelName.setFont(new Font("Serif", Font.BOLD, 25));
        hotelName.setForeground(Color.WHITE);

        header.add(hotelName, BorderLayout.WEST);

        // BACKGROUND IMAGE
        ImageIcon icon = new ImageIcon("images/customer.jpg");
        Image image = icon.getImage();

        JPanel content = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.drawImage(image, 0, 0,
                    getWidth(), getHeight(), this);
            }
        };

        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 20, 30)
        );

        // TITLE
        JLabel title = new JLabel("CUSTOMER MANAGEMENT");
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setForeground(new Color(255, 244, 226));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
            "Manage hotel customer information here."
        );
        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setForeground(Color.WHITE);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(title);
        content.add(Box.createVerticalStrut(10));
        content.add(description);

        // CUSTOMER FORM
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 15, 12));
        formPanel.setOpaque(false);
        formPanel.setMaximumSize(new Dimension(700, 170));

        JLabel idLabel = new JLabel("Customer ID:");
        JTextField idField = new JTextField();

        JLabel nameLabel = new JLabel("Customer Name:");
        JTextField nameField = new JTextField();

        JLabel phoneLabel = new JLabel("Phone Number:");
        JTextField phoneField = new JTextField();

        JLabel emailLabel = new JLabel("Email Address:");
        JTextField emailField = new JTextField();

        Font labelFont = new Font("Arial", Font.BOLD, 14);

        idLabel.setFont(labelFont);
        nameLabel.setFont(labelFont);
        phoneLabel.setFont(labelFont);
        emailLabel.setFont(labelFont);

        idLabel.setForeground(Color.WHITE);
        nameLabel.setForeground(Color.WHITE);
        phoneLabel.setForeground(Color.WHITE);
        emailLabel.setForeground(Color.WHITE);

        formPanel.add(idLabel);
        formPanel.add(idField);
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(phoneLabel);
        formPanel.add(phoneField);
        formPanel.add(emailLabel);
        formPanel.add(emailField);

        content.add(Box.createVerticalStrut(25));
        content.add(formPanel);

        // BUTTONS
        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 10, 15)
        );
        buttonPanel.setOpaque(false);

        JButton addBtn = new JButton("Add Customer");
        JButton updateBtn = new JButton("Update Customer");
        JButton deleteBtn = new JButton("Delete Customer");
        JButton clearBtn = new JButton("Clear Fields");

        // BUTTON COLORS
        JButton[] buttons = {
            addBtn, updateBtn, deleteBtn, clearBtn
        };

        for (JButton button : buttons) {
            button.setBackground(new Color(75, 48, 32));
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            button.setFont(new Font("Arial", Font.BOLD, 12));
            button.setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                        new Color(214, 173, 104), 1
                    ),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
                )
            );
            button.setOpaque(true);
        }

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);

        content.add(buttonPanel);

        // CUSTOMER TABLE
        String[] columns = {
            "Customer ID", "Name", "Phone", "Email"
        };

        DefaultTableModel tableModel =
            new DefaultTableModel(columns, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        JTable customerTable = new JTable(tableModel);

        customerTable.setRowHeight(25);
        customerTable.setBackground(Color.WHITE);
        customerTable.setForeground(new Color(75, 48, 32));
        customerTable.setSelectionBackground(new Color(214, 173, 104));
        customerTable.setSelectionForeground(Color.BLACK);

        customerTable.getTableHeader().setBackground(
            new Color(75, 48, 32)
        );
        customerTable.getTableHeader().setForeground(Color.WHITE);
        customerTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        ArrayList<String[]> customerList =
            CustomerFile.loadCustomers();

        // LOAD SAVED CUSTOMERS
        for (String[] customer : customerList) {
            tableModel.addRow(customer);
        }

        JScrollPane scrollPane = new JScrollPane(customerTable);
        scrollPane.setPreferredSize(new Dimension(700, 150));

        content.add(Box.createVerticalStrut(10));
        content.add(scrollPane);

        // ADD CUSTOMER
        addBtn.addActionListener(e -> {

            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();

            if (id.isEmpty() || name.isEmpty() ||
                phone.isEmpty() || email.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
                return;
            }

            for (String[] c : customerList) {

                if (c[0].equalsIgnoreCase(id)) {
                    JOptionPane.showMessageDialog(this,
                        "Customer ID already exists!");
                    return;
                }
            }

            String[] customer = {id, name, phone, email};

            customerList.add(customer);
            tableModel.addRow(customer);

            CustomerFile.saveCustomers(customerList);

            JOptionPane.showMessageDialog(this,
                "Customer Added Successfully!");

            clearFields(idField, nameField, phoneField, emailField);
        });

        // SELECT CUSTOMER FROM TABLE
        customerTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = customerTable.getSelectedRow();

                if (row != -1) {

                    idField.setText(
                        tableModel.getValueAt(row, 0).toString()
                    );

                    nameField.setText(
                        tableModel.getValueAt(row, 1).toString()
                    );

                    phoneField.setText(
                        tableModel.getValueAt(row, 2).toString()
                    );

                    emailField.setText(
                        tableModel.getValueAt(row, 3).toString()
                    );
                }
            }
        });

        // UPDATE CUSTOMER
        updateBtn.addActionListener(e -> {

            int row = customerTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                    "Select a customer first!");
                return;
            }

            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();

            if (id.isEmpty() || name.isEmpty() ||
                phone.isEmpty() || email.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
                return;
            }

            for (int i = 0; i < customerList.size(); i++) {

                if (i != row &&
                    customerList.get(i)[0].equalsIgnoreCase(id)) {

                    JOptionPane.showMessageDialog(this,
                        "Customer ID already exists!");
                    return;
                }
            }

            String[] customer = {id, name, phone, email};

            customerList.set(row, customer);

            for (int i = 0; i < 4; i++) {
                tableModel.setValueAt(customer[i], row, i);
            }

            CustomerFile.saveCustomers(customerList);

            JOptionPane.showMessageDialog(this,
                "Customer Updated Successfully!");

            clearFields(idField, nameField, phoneField, emailField);
            customerTable.clearSelection();
        });

        // DELETE CUSTOMER
        deleteBtn.addActionListener(e -> {

            int row = customerTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                    "Select a customer first!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this customer?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                customerList.remove(row);
                tableModel.removeRow(row);

                CustomerFile.saveCustomers(customerList);

                clearFields(idField, nameField, phoneField, emailField);
                customerTable.clearSelection();

                JOptionPane.showMessageDialog(this,
                    "Customer Deleted Successfully!");
            }
        });

        // CLEAR FIELDS
        clearBtn.addActionListener(e -> {

            clearFields(idField, nameField, phoneField, emailField);
            customerTable.clearSelection();
        });

        // ADD COMPONENTS
        add(header, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);

        setVisible(true);
    }

    // CLEAR TEXT FIELDS METHOD
    private void clearFields(
        JTextField id,
        JTextField name,
        JTextField phone,
        JTextField email
    ) {
        id.setText("");
        name.setText("");
        phone.setText("");
        email.setText("");
    }
}
