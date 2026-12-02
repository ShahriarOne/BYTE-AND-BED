
package Customer;

import java.io.*;
import java.util.ArrayList;

public class CustomerFile {

    // Save customer information
    public static void saveCustomers(ArrayList<String[]> customers) {

        try {
            File folder = new File("data");
            folder.mkdirs();

            FileWriter writer = new FileWriter("data/customers.txt");

            for (String[] customer : customers) {
                writer.write(
                    customer[0] + "|" +
                    customer[1] + "|" +
                    customer[2] + "|" +
                    customer[3] + "\n"
                );
            }

            writer.close();
        }
        catch (IOException e) {
            System.out.println("Error saving customer data!");
        }
    }

    // Load customer information
    public static ArrayList<String[]> loadCustomers() {

        ArrayList<String[]> customers = new ArrayList<>();

        try {
            File file = new File("data/customers.txt");

            if (!file.exists()) {
                return customers;
            }

            BufferedReader reader = new BufferedReader(
                new FileReader(file)
            );

            String line;

            while ((line = reader.readLine()) != null) {

                String[] customer = line.split("\\|", -1);

                if (customer.length == 4) {
                    customers.add(customer);
                }
            }

            reader.close();
        }
        catch (IOException e) {
            System.out.println("Error loading customer data!");
        }

        return customers;
    }
}
