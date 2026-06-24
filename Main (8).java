import java.io.*;
import java.util.Scanner;
/**
Name: Viet Nguyen
Class: Java II
Assignment: Human Resources 2
*/

public class Main {

    public static void main(String[] args) {
        DoublyLinkedSortedList data = new DoublyLinkedSortedList();
        loadData("ace.csv", data);

        Node link = data.getFirst();
        HurricaneRowData dat = link.getValue();
        int max_year = dat.getYear();
        System.out.println("Year of max ace: " + max_year);
        System.out.println("All data in order of Ace:");
        System.out.println(data);

        writeResults(max_year, data, "hurricane_results.txt");

        System.out.println();
        boolean test1 = testInsertionCount();
        boolean test2 = testSortedOrder();
        System.out.println("Test 1 (insertion count): " + (test1 ? "PASSED" : "FAILED"));
        System.out.println("Test 2 (sorted order maintained): " + (test2 ? "PASSED" : "FAILED"));
    }

    private static void loadData(String filename, DoublyLinkedSortedList data) {
        try (Scanner sc = new Scanner(new File(filename))) {
            if (sc.hasNextLine()) sc.nextLine();

            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts      = line.split(",");
                int year            = Integer.parseInt(parts[0].trim());
                int aceIndex        = Integer.parseInt(parts[1].trim());
                int tropicalStorms  = Integer.parseInt(parts[2].trim());
                int hurricanes      = Integer.parseInt(parts[3].trim());
                int majorHurricanes = Integer.parseInt(parts[4].trim());

                data.insert(new HurricaneRowData(year, aceIndex, tropicalStorms,
                                                 hurricanes, majorHurricanes));
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: " + filename + " not found.");
        }
    }

    private static void writeResults(int maxYear, DoublyLinkedSortedList data, String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("Year of max ace: " + maxYear);
            pw.println("All data in order of Ace:");
            pw.println(data);
            System.out.println("\nResults written to: " + filename);
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }

    private static boolean testInsertionCount() {
        DoublyLinkedSortedList list = new DoublyLinkedSortedList();
        list.insert(new HurricaneRowData(2001, 50, 5, 3, 1));
        list.insert(new HurricaneRowData(2002, 80, 6, 4, 2));
        list.insert(new HurricaneRowData(2003, 20, 4, 2, 0));
        return list.size() == 3;
    }

    private static boolean testSortedOrder() {
        DoublyLinkedSortedList list = new DoublyLinkedSortedList();
        list.insert(new HurricaneRowData(2001, 50, 5, 3, 1));
        list.insert(new HurricaneRowData(2002, 80, 6, 4, 2));
        list.insert(new HurricaneRowData(2003, 20, 4, 2, 0));

        Node first = list.getFirst();
        Node last  = list.getLast();

        return first.getValue().getAceIndex() == 80
            && last.getValue().getAceIndex() == 20;
    }
}
