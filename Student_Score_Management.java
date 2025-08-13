
import java.io.*;
import java.util.*;

/**
 * Represents a Student with a unique ID, name, and score.
 */
class Student {

    private final String name;
    private final int id;
    private final double score;

    /**
     * Constructs a new Student object.
     *
     * @param name The name of the student.
     * @param id The unique ID of the student.
     * @param score The student's score.
     */
    public Student(String name, int id, double score) {
        this.name = name;
        this.id = id;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getScore() {
        return score;
    }

    /**
     * Provides a formatted string representation of the student using ANSI
     * colors.
     *
     * @return A colored string with student details.
     */
    @Override
    public String toString() {
        return String.format("%sID: %-5d%s Name: %-15s%s Score: %.2f%s",
                Student_Score_Management.BLUE, id,
                Student_Score_Management.GREEN, name,
                Student_Score_Management.YELLOW, score,
                Student_Score_Management.RESET);
    }

    /**
     * Converts student data to a CSV formatted string for file storage.
     *
     * @return A comma-separated string of student details.
     */
    public String toCSV() {
        return id + "," + name + "," + score;
    }

    /**
     * Creates a Student object from a CSV formatted string.
     *
     * @param line A comma-separated string containing student data.
     * @return A new Student object.
     */
    public static Student fromCSV(String line) {
        String[] parts = line.split(",");
        return new Student(parts[1], Integer.parseInt(parts[0]), Double.parseDouble(parts[2]));
    }
}

/**
 * Main class for the Student Score Management System. Manages a list of
 * students, including adding, searching, sorting, and file I/O.
 */
public class Student_Score_Management {

    // ANSI escape codes for console colors and formatting. Made public for use in the Student class.
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String BOLD = "\u001B[1m";

    private static final List<Student> studentList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static int nextId = 101;
    private static final String FILE_NAME = "students.csv";

    public static void main(String[] args) {
        try {
            loadFromFile();
        } catch (FileNotFoundException e) {
            System.out.println(RED + "❌ File not found. Starting with an empty list." + RESET);
        }

        String choice;
        do {
            printMenu();
            choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" ->
                    addStudent();
                case "2" ->
                    searchStudent();
                case "3" ->
                    showTopper();
                case "4" ->
                    sortStudents();
                case "5" ->
                    deleteStudent();
                case "6" ->
                    saveToFile();
                case "7" ->
                    displayAll();
                case "8" -> {
                    System.out.println(BLUE + "👋 Exiting... Saving your data." + RESET);
                    saveToFile();
                }
                default ->
                    System.out.println(RED + "❌ Invalid option! Please enter 1-8." + RESET);
            }
        } while (!choice.equals("8"));
    }

    /**
     * Displays the main menu options to the user.
     */
    private static void printMenu() {
        System.out.println(BOLD + BLUE + "\n=========== 📘 Student Management System ===========\n" + RESET);
        System.out.println(GREEN + "1️⃣  Add Student");
        System.out.println("2️⃣  Search Student by Name");
        System.out.println("3️⃣  Show Topper");
        System.out.println("4️⃣  Sort Students (Name or Score)");
        System.out.println("5️⃣  Delete Student by ID");
        System.out.println("6️⃣  Save to File");
        System.out.println("7️⃣  View All Students");
        System.out.println("8️⃣  Exit" + RESET);
        System.out.print(YELLOW + "\n👉 Enter your choice (1-8): " + RESET);
    }

    /**
     * Adds a new student to the list with user-provided name and score.
     */
    private static void addStudent() {
        System.out.print(YELLOW + "Enter student name: " + RESET);
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println(RED + "❌ Name cannot be empty." + RESET);
            return;
        }

        System.out.print(YELLOW + "Enter student score: " + RESET);
        try {
            double score = Double.parseDouble(scanner.nextLine().trim());
            if (score < 0 || score > 100) {
                System.out.println(RED + "❌ Score must be between 0 and 100." + RESET);
                return;
            }
            Student s = new Student(name, nextId++, score);
            studentList.add(s);
            System.out.println(GREEN + "✅ Student added: " + s + RESET);
        } catch (NumberFormatException e) {
            System.out.println(RED + "❌ Invalid score input." + RESET);
        }
    }

    /**
     * Searches for and displays a student by their name.
     */
    private static void searchStudent() {
        if (checkIfListIsEmpty("search for a student")) {
            return;
        }

        System.out.print(YELLOW + "Enter name to search: " + RESET);
        String name = scanner.nextLine().trim();
        boolean found = false;

        for (Student s : studentList) {
            if (s.getName().equalsIgnoreCase(name)) {
                System.out.println(GREEN + "🔍 Found: " + s + RESET);
                found = true;
            }
        }

        if (!found) {
            System.out.println(RED + "❌ No student found with name '" + name + "'." + RESET);
        }
    }

    /**
     * Finds and displays the student with the highest score.
     */
    private static void showTopper() {
        if (checkIfListIsEmpty("find the topper")) {
            return;
        }
        Student topper = Collections.max(studentList, Comparator.comparingDouble(Student::getScore));
        System.out.println(BOLD + GREEN + "🏆 Topper: " + topper + RESET);
    }

    /**
     * Sorts the student list by name or score based on user choice.
     */
    private static void sortStudents() {
        if (checkIfListIsEmpty("sort students")) {
            return;
        }

        System.out.print(YELLOW + "Sort by 1️⃣  Name or 2️⃣  Score: " + RESET);
        String input = scanner.nextLine().trim();
        switch (input) {
            case "1" -> {
                studentList.sort(Comparator.comparing(Student::getName));
                System.out.println(GREEN + "✅ Sorted by name." + RESET);
            }
            case "2" -> {
                studentList.sort(Comparator.comparingDouble(Student::getScore).reversed());
                System.out.println(GREEN + "✅ Sorted by score (high to low)." + RESET);
            }
            default -> {
                System.out.println(RED + "❌ Invalid sort option." + RESET);
                return;
            }
        }
        displayAll();
    }

    /**
     * Deletes a student from the list by their ID, with a confirmation step.
     */
    private static void deleteStudent() {
        if (checkIfListIsEmpty("delete a student")) {
            return;
        }

        System.out.print(YELLOW + "Enter student ID to delete: " + RESET);
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Optional<Student> studentOpt = studentList.stream().filter(s -> s.getId() == id).findFirst();

            if (studentOpt.isEmpty()) {
                System.out.println(RED + "❌ Student ID not found." + RESET);
                return;
            }

            System.out.print(RED + "⚠️ Confirm deletion of student " + studentOpt.get().getName() + "? (y/n): " + RESET);
            String confirm = scanner.nextLine().trim().toLowerCase();

            if (confirm.equals("y")) {
                studentList.remove(studentOpt.get());
                System.out.println(GREEN + "✅ Student removed." + RESET);
            } else {
                System.out.println(YELLOW + "🚫 Deletion cancelled." + RESET);
            }

        } catch (NumberFormatException e) {
            System.out.println(RED + "❌ Invalid ID format." + RESET);
        }
    }

    /**
     * Saves all students from the list to a CSV file.
     */
    private static void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : studentList) {
                writer.println(s.toCSV());
            }
            System.out.println(GREEN + "💾 Saved " + studentList.size() + " student(s) to '" + FILE_NAME + "'." + RESET);
        } catch (IOException e) {
            System.out.println(RED + "❌ Error writing to file." + RESET);
        }
    }

    /**
     * Loads student data from a CSV file into the student list.
     *
     * @throws FileNotFoundException if the file does not exist.
     */
    private static void loadFromFile() throws FileNotFoundException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            throw new FileNotFoundException();
        }

        int count = 0;
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                Student s = Student.fromCSV(fileScanner.nextLine());
                studentList.add(s);
                nextId = Math.max(nextId, s.getId() + 1);
                count++;
            }
            System.out.println(GREEN + "📁 Loaded " + count + " student(s) from file." + RESET);
        }
    }

    /**
     * Displays all students in the list.
     */
    private static void displayAll() {
        if (checkIfListIsEmpty("display all students")) {
            return;
        }
        System.out.println(BOLD + "\n📋 Current Students:" + RESET);
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    /**
     * Checks if the student list is empty and prints an informative message.
     *
     * @param action The action that cannot be performed on an empty list.
     * @return true if the list is empty, false otherwise.
     */
    private static boolean checkIfListIsEmpty(String action) {
        if (studentList.isEmpty()) {
            System.out.println(YELLOW + "⚠️ Cannot " + action + " as the student list is empty." + RESET);
            return true;
        }
        return false;
    }
}
