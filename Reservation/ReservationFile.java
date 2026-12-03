
package Reservation;

import java.io.*;
import java.util.ArrayList;

public class ReservationFile {

    // Save reservation information
    public static void saveReservations(ArrayList<String[]> reservations) {

        try {
            File folder = new File("data");
            folder.mkdirs();

            FileWriter writer = new FileWriter("data/reservations.txt");

            for (String[] reservation : reservations) {

                writer.write(
                    reservation[0] + "|" +
                    reservation[1] + "|" +
                    reservation[2] + "|" +
                    reservation[3] + "|" +
                    reservation[4] + "\n"
                );
            }

            writer.close();
        }
        catch (IOException e) {
            System.out.println("Error saving reservation data!");
        }
    }

    // Load reservation information
    public static ArrayList<String[]> loadReservations() {

        ArrayList<String[]> reservations = new ArrayList<>();

        try {
            File file = new File("data/reservations.txt");

            if (!file.exists()) {
                return reservations;
            }

            BufferedReader reader =
                new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] reservation = line.split("\\|", -1);

                if (reservation.length == 5) {
                    reservations.add(reservation);
                }
            }

            reader.close();
        }
        catch (IOException e) {
            System.out.println("Error loading reservation data!");
        }

        return reservations;
    }
}
