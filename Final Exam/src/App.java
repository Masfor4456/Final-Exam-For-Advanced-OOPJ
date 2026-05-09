/**
 * Name: Mason Ford
 * Date: 2026-05-09
 * Assignment: SDC330 Performance Assessment - Constructors and Access Specifiers
 * Description: Main application that creates buildings, prints them iteratively
 * and recursively, and writes/reads a log file.
 *
 * Concepts demonstrated:
 * - Polymorphism: ArrayList<Building> stores House objects.
 * - Text File Data Storage/Retrieval: log file is written and then read back.
 * - Use of Constructors: objects are created with constructors.
 * - Inheritance, Composition, Abstract Classes, Access Specifiers:
 *   demonstrated through the supporting classes.
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class App {
    private static final String STUDENT_NAME = "Mason Ford";
    private static final String LOG_FILE = "MasonFord_log.txt";

    public static void main(String[] args) {
        try {
            // Text file storage: create/clear the log file at the start.
            clearLogFile();
            logStatus("Starting the application.");

            System.out.println(STUDENT_NAME + " - Week 5 Final Practical Exam");
            System.out.println();
            System.out.println("Iterative Printing of Buildings");
            System.out.println();

            // Polymorphism: the list is typed as Building, but it stores House objects.
            ArrayList<Building> buildings = new ArrayList<>();

            buildings.add(new House(5, new Door(56, "Dark Brown"), new Kitchen("Modern", "Maytag")));
            buildings.add(new House(4, new Door(48, "Blue"), new Kitchen("Country", "Whirlpool")));
            buildings.add(new House(8, new Door(36, "Green"), new Kitchen("Chef's", "Bosch")));
            buildings.add(new House(9, new Door(108, "Black"), new Kitchen("Farmhouse", "GE")));
            buildings.add(new House(3, new Door(96, "White"), new Kitchen("Minimalist", "Kenmore")));

            logStatus("Buildings ArrayList created and filled.");

            printBuildingsIteratively(buildings);
            logStatus("Iterative print complete.");

            System.out.println();
            System.out.println("Recursive Printing of Buildings");
            System.out.println();

            printBuildingsRecursively(buildings, 0);
            logStatus("Recursive print complete.");

            logStatus("Preparing to display log file.");

            System.out.println();
            System.out.println("Contents of Log File:");
            printLogFile();

            logStatus("Program terminating.");
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    // Iterative print function required by the assignment.
    public static void printBuildingsIteratively(ArrayList<Building> buildings) {
        for (Building building : buildings) {
            System.out.println(building);
            System.out.println();
        }
    }

    // Recursive print function required by the assignment.
    public static void printBuildingsRecursively(ArrayList<Building> buildings, int index) {
        if (index >= buildings.size()) {
            return;
        }

        System.out.println(buildings.get(index));
        System.out.println();

        printBuildingsRecursively(buildings, index + 1);
    }

    // Text file data storage.
    public static void logStatus(String message) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            writer.write(message);
            writer.newLine();
        }
    }

    // Create or clear the log file before writing to it.
    public static void clearLogFile() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, false))) {
            writer.write("Log started.");
            writer.newLine();
        }
    }

    // Text file data retrieval.
    public static void printLogFile() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(LOG_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}