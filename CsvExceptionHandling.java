package Task5;

import java.io.*;
public class CsvExceptionHandling {

	public static void main(String[] args) {
		BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader("products.csv"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                
                if (parts.length != 3) {
                    throw new InvalidProductDataException("Invalid row: " + line);
                }

                String id = parts[0];
                String name = parts[1];
                double price;

                try {
                    price = Double.parseDouble(parts[2]);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid price for product: " + name);
                    continue; // skip invalid row
                }

                System.out.println("ID: " + id + ", Name: " + name + ", Price: " + price);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        } catch (InvalidProductDataException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (reader != null)
                    reader.close();
                System.out.println("File closed safely.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
		
	}

}
