
package Rooms;

import java.io.*;
import java.util.ArrayList;

public class RoomFile {

    // Save all room information
    public static void saveRooms(ArrayList<String[]> rooms) {

        try {
            File folder = new File("data");
            folder.mkdirs();

            FileWriter writer = new FileWriter("data/rooms.txt");

            for (String[] room : rooms) {

                writer.write(
                    room[0] + "|" +
                    room[1] + "|" +
                    room[2] + "\n"
                );
            }

            writer.close();
        }
        catch (IOException e) {
            System.out.println("Error saving room data!");
        }
    }

    // Load room information
    public static ArrayList<String[]> loadRooms() {

        ArrayList<String[]> rooms = new ArrayList<>();

        try {
            File file = new File("data/rooms.txt");

            if (!file.exists()) {
                return rooms;
            }

            BufferedReader reader =
                new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] room = line.split("\\|", -1);

                if (room.length == 3) {
                    rooms.add(room);
                }
            }

            reader.close();
        }
        catch (IOException e) {
            System.out.println("Error loading room data!");
        }

        return rooms;
    }
}
