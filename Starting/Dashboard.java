
package Starting;

import Customer.CustomerFrame;
import javax.swing.*;
import java.awt.*;
import Rooms.RoomFrame;
import Reservation.ReservationFrame;

public class Dashboard extends JFrame {

    public Dashboard() {

        // Window settings
        setTitle("BYTE & BED - Hotel Reservation System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load background image
        ImageIcon icon = new ImageIcon("images/hotel.jpg");
        Image image = icon.getImage();

        // Background panel
        JPanel panel = new JPanel(new BorderLayout()) {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.drawImage(image, 0, 0,
                        getWidth(), getHeight(), this);
            }
        };

        // HEADER
        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(new Color(75, 48, 32));
        header.setPreferredSize(new Dimension(1000, 95));

        header.setBorder(
            BorderFactory.createEmptyBorder(10, 30, 10, 30)
        );

        JLabel hotelName = new JLabel("BYTE & BED");

        hotelName.setFont(
            new Font("Serif", Font.BOLD, 30)
        );

        hotelName.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "SMART HOTEL RESERVATION & MANAGEMENT SYSTEM"
        );

        subtitle.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        subtitle.setForeground(
            new Color(230, 195, 145)
        );

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));

        titlePanel.setOpaque(false);

        titlePanel.add(hotelName);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);


        // BOTTOM MENU
        JPanel menu = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 35, 25)
        );

        menu.setBackground(new Color(75, 48, 32));

        menu.setPreferredSize(new Dimension(1000, 85));


        // Create buttons
        JButton customerBtn = createButton("Manage Customers");
         // Customer button functionality
        customerBtn.addActionListener(e -> {
            new CustomerFrame();
        });

        
        JButton roomBtn = createButton("Manage Rooms");
        roomBtn.addActionListener(e -> new RoomFrame());

        JButton reservationBtn = createButton(
            "Manage Reservations"
        );
        reservationBtn.addActionListener(e -> new ReservationFrame());


       


        // Add buttons to menu
        menu.add(customerBtn);
        menu.add(roomBtn);
        menu.add(reservationBtn);


        // Add components to background panel
        panel.add(header, BorderLayout.NORTH);
        panel.add(menu, BorderLayout.SOUTH);


        // Add background panel to window
        setContentPane(panel);

    }


    // Button design method
    public JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        button.setForeground(Color.WHITE);

        button.setBackground(
            new Color(105, 70, 45)
        );

        button.setFocusPainted(false);

        button.setBorder(
            BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(
                    new Color(214, 173, 104), 1
                ),

                BorderFactory.createEmptyBorder(
                    12, 20, 12, 20
                )
            )
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

}
