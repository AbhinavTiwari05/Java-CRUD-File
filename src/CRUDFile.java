import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CRUDFile {

    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ensure file exists
        try {
            Path p = Paths.get(FILE_NAME);
            if (Files.notExists(p)) Files.createFile(p);
        } catch (IOException e) {
            System.out.println("Could not create data file: " + e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\n===== FILE CRUD MENU =====");
            System.out.println("1. Insert");
            System.out.println("2. Read All");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            String c = sc.nextLine().trim();
            if (c.isEmpty()) continue;

            int choice;
            try {
                choice = Integer.parseInt(c);
            } catch (NumberFormatException ex) {
                System.out.println("Enter a valid number (1-5).");
                continue;
            }

            try {
                if (choice == 1) insertStudent(sc);
                else if (choice == 2) readStudents();
                else if (choice == 3) updateStudent(sc);
                else if (choice == 4) deleteStudent(sc);
                else if (choice == 5) {
                    System.out.println("Exiting...");
                    break;
                } else System.out.println("Invalid option.");
            } catch (Exception e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }

        sc.close();
    }

    // Create / Insert
    public static void insertStudent(Scanner sc) throws Exception {
        System.out.print("Enter ID: ");
        int id = readInt(sc);
        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter Marks: ");
        int marks = readInt(sc);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(id + "," + escapeCommas(name) + "," + marks);
            bw.newLine();
        }

        System.out.println("Record inserted!");
    }

    // Read
    public static void readStudents() throws Exception {
        File file = new File(FILE_NAME);
        if (!file.exists() || file.length() == 0) {
            System.out.println("\nNo records found.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("\nID\tName\tMarks");
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = splitLine(line);
                String name = data.length > 1 ? data[1] : "";
                String marks = data.length > 2 ? data[2] : "";
                System.out.println(data[0] + "\t" + name + "\t" + marks);
            }
        }
    }

    // Update
    public static void updateStudent(Scanner sc) throws Exception {
        System.out.print("Enter ID to update: ");
        int id = readInt(sc);

        File input = new File(FILE_NAME);
        File temp = new File("temp.txt");

        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader(input));
             BufferedWriter bw = new BufferedWriter(new FileWriter(temp))) {

            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = splitLine(line);
                int lineId = Integer.parseInt(data[0]);
                if (lineId == id) {
                    System.out.print("Enter new marks: ");
                    int newMarks = readInt(sc);
                    bw.write(id + "," + data[1] + "," + newMarks);
                    found = true;
                } else {
                    bw.write(line);
                }
                bw.newLine();
            }
        }

        if (!input.delete() || !temp.renameTo(input)) {
            throw new IOException("Could not replace data file.");
        }

        System.out.println(found ? "Record updated!" : "ID not found.");
    }

    // Delete
    public static void deleteStudent(Scanner sc) throws Exception {
        System.out.print("Enter ID to delete: ");
        int id = readInt(sc);

        File input = new File(FILE_NAME);
        File temp = new File("temp.txt");

        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader(input));
             BufferedWriter bw = new BufferedWriter(new FileWriter(temp))) {

            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = splitLine(line);
                int lineId = Integer.parseInt(data[0]);
                if (lineId == id) {
                    found = true; // skip writing = delete
                } else {
                    bw.write(line);
                    bw.newLine();
                }
            }
        }

        if (!input.delete() || !temp.renameTo(input)) {
            throw new IOException("Could not replace data file.");
        }

        System.out.println(found ? "Record deleted!" : "ID not found.");
    }

    // Helpers

    private static int readInt(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    // Allow names containing commas by escaping them when writing; simple approach
    private static String escapeCommas(String s) {
        return s.replace(",", "\\,");
    }

    // Split on commas that are not escaped
    private static String[] splitLine(String line) {
        List<String> parts = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean esc = false;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (esc) {
                cur.append(ch);
                esc = false;
            } else if (ch == '\\') {
                esc = true;
            } else if (ch == ',') {
                parts.add(cur.toString());
                cur.setLength(0);
            } else {
                cur.append(ch);
            }
        }
        parts.add(cur.toString());
        return parts.toArray(new String[0]);
    }
}
