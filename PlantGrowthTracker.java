
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

// Stores information about one plant
class PlantRecord {
    int id;
    String name;
    double initialHeight;
    double currentHeight;

    PlantRecord(int id, String name,
                double initialHeight, double currentHeight) {
        this.id = id;
        this.name = name;
        this.initialHeight = initialHeight;
        this.currentHeight = currentHeight;
    }

    // Calculates plant growth
    double getGrowth() {
        return currentHeight - initialHeight;
    }

    void display() {
        System.out.println("Plant ID: " + id);
        System.out.println("Plant Name: " + name);
        System.out.println("Initial Height: " + initialHeight + " cm");
        System.out.println("Current Height: " + currentHeight + " cm");
        System.out.println("Total Growth: " + getGrowth() + " cm");
        System.out.println("---------------------------");
    }
}

public class PlantGrowthTracker {

    static ArrayList<PlantRecord> plants = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "plants.txt";

    // Save plant records into a text file
    static void savePlants() {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            for (PlantRecord p : plants) {
                writer.write(
                    p.id + "," +
                    p.name + "," +
                    p.initialHeight + "," +
                    p.currentHeight + "\n"
                );
            }
            System.out.println("Plant records saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving plant records.");
        }
    }

    // Load plant records from the text file (runs at program start)
    static void loadPlants() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; // first run, nothing to load
        }

        try (Scanner fileReader = new Scanner(file)) {
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length != 4) {
                    continue; // skip badly formatted lines
                }
                try {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    double initial = Double.parseDouble(parts[2]);
                    double current = Double.parseDouble(parts[3]);
                    plants.add(new PlantRecord(id, name, initial, current));
                } catch (NumberFormatException e) {
                    // skip lines with bad numbers
                }
            }
            System.out.println(plants.size() + " plant record(s) loaded.");
        } catch (IOException e) {
            System.out.println("Error loading plant records.");
        }
    }

    // Add a new plant
    static void addPlant() {
        System.out.print("Enter Plant ID: ");
        int id = Integer.parseInt(sc.nextLine());

        // Check whether ID already exists
        for (PlantRecord p : plants) {
            if (p.id == id) {
                System.out.println("This ID already exists!");
                return;
            }
        }

        System.out.print("Enter Plant Name: ");
        String name = sc.nextLine().replace(",", " "); // commas would break the save file

        System.out.print("Enter Initial Height (cm): ");
        double initial = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Current Height (cm): ");
        double current = Double.parseDouble(sc.nextLine());

        if (initial < 0 || current < initial) {
            System.out.println("Invalid height. Please check your values.");
            return;
        }

        plants.add(new PlantRecord(id, name, initial, current));
        savePlants(); // auto-save after every addition

        System.out.println("Plant added successfully!");
    }

    // Display all plants
    static void viewPlants() {
        if (plants.isEmpty()) {
            System.out.println("No plant records available.");
            return;
        }

        for (PlantRecord p : plants) {
            p.display();
        }
    }

    // Search for a plant
    static void searchPlant() {
        System.out.print("Enter Plant ID to search: ");
        int id = Integer.parseInt(sc.nextLine());

        for (PlantRecord p : plants) {
            if (p.id == id) {
                System.out.println("Plant found!");
                p.display();
                return;
            }
        }

        System.out.println("Plant not found.");
    }

    // Calculate average growth
    static void averageGrowth() {
        if (plants.isEmpty()) {
            System.out.println("No plant records available.");
            return;
        }

        double total = 0;
        for (PlantRecord p : plants) {
            total = total + p.getGrowth();
        }

        double average = total / plants.size();
        System.out.println("Average Plant Growth: " + average + " cm");
    }

    // Find the plant with maximum growth
    static void highestGrowth() {
        if (plants.isEmpty()) {
            System.out.println("No plant records available.");
            return;
        }

        PlantRecord highest = plants.get(0);
        for (PlantRecord p : plants) {
            if (p.getGrowth() > highest.getGrowth()) {
                highest = p;
            }
        }

        System.out.println("Plant with Highest Growth:");
        highest.display();
    }

    // Main menu
    public static void main(String[] args) {

        loadPlants(); // load saved plants when the program starts
     System.out.println("Looking for: " + new File(FILE_NAME).getAbsolutePath());
        int choice;

        do {
            System.out.println("\n===== PLANT GROWTH MONITORING SYSTEM =====");
            System.out.println("1. Add Plant");
            System.out.println("2. View All Plants");
            System.out.println("3. Search Plant");
            System.out.println("4. Calculate Average Growth");
            System.out.println("5. Find Highest Growth");
            System.out.println("6. Exit");
            System.out.println("7. Save Plant Records");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addPlant();
                        break;
                    case 2:
                        viewPlants();
                        break;
                    case 3:
                        searchPlant();
                        break;
                    case 4:
                        averageGrowth();
                        break;
                    case 5:
                        highestGrowth();
                        break;
                    case 6:
                        savePlants(); // save on exit too
                        System.out.println("Thank you for using the system!");
                        break;
                    case 7:
                        savePlants(); // was SavePlants() - Java is case-sensitive
                        break;
                    default:
                        System.out.println("Please enter a number from 1 to 7.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = 0;
            }

        } while (choice != 6);

        sc.close();
    }
}