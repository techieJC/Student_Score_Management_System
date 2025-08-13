# Student Score Management System

![Java](https://img.shields.io/badge/Java-11%2B-orange)
![License](https://img.shields.io/badge/License-MIT-blue)

A comprehensive, command-line based Student Score Management System built in Java. This application allows users to manage a list of students, including their names, unique IDs, and scores. It features a user-friendly, color-coded interface for easy navigation and provides data persistence by saving records to a CSV file.

## 🌟 Features

-   **Add Student**: Add new students with a name and a score (0-100). A unique ID is automatically generated.
-   **Search Student**: Search for students by name (case-insensitive).
-   **Show Topper**: Instantly find and display the student with the highest score.
-   **Sort Records**: Sort the student list alphabetically by name or numerically by score (descending).
-   **Delete Student**: Remove a student from the records by their unique ID, with a confirmation prompt to prevent accidental deletion.
-   **Persistent Storage**: Automatically loads student data from `students.csv` on startup and saves all changes back to the file upon exit or when manually triggered.
-   **View All Students**: Display a clean, formatted, and color-coded list of all students.
-   **User-Friendly CLI**: A colorful and intuitive command-line interface for a better user experience.

## ⚙️ How It Works

The application operates from a single entry point in the `Student_Score_Management` class. It uses an `ArrayList` to manage the student objects in memory.

1.  **Startup**: The program first attempts to load existing student records from the `students.csv` file located in the same directory.
2.  **Menu**: A menu is displayed with options to perform various CRUD (Create, Read, Update, Delete) operations.
3.  **User Input**: The application waits for user input to select an option.
4.  **File I/O**: The `Student` class includes helper methods (`toCSV`, `fromCSV`) to easily serialize and deserialize student data for file storage. All data is saved to `students.csv` when the user selects the save option or exits the program.

## 🚀 Getting Started

### Prerequisites

-   Java Development Kit (JDK) 11 or higher.

### How to Run

1.  **Clone the repository or download the source code.**
    ```sh
    git clone https://github.com/your-username/your-repo-name.git
    ```

2.  **Navigate to the project directory.**
    ```sh
    cd your-repo-name
    ```

3.  **Compile the Java source file.**
    ```sh
    javac Student_Score_Management.java
    ```

4.  **Run the application.**
    ```sh
    java Student_Score_Management
    ```
    The program will start, and you will see the main menu in your console.

## 📸 Screenshots

### Main Menu
Here is what the main menu looks like in the console.

```sh
=========== 📘 Student Management System ===========

1️⃣  Add Student
2️⃣  Search Student by Name
3️⃣  Show Topper
4️⃣  Sort Students (Name or Score)
5️⃣  Delete Student by ID
6️⃣  Save to File
7️⃣  View All Students
8️⃣  Exit

👉 Enter your choice (1-8):
```

### Sample Interaction
A quick look at adding, displaying, and finding the topper.

```sh
# Add first student
👉 Enter your choice (1-8): 1
Enter student name: John Doe
Enter student score: 95.5
✅ Student added: ID: 101   Name: John Doe         Score: 95.50

# Add second student
👉 Enter your choice (1-8): 1
Enter student name: Jane Smith
Enter student score: 98.2
✅ Student added: ID: 102   Name: Jane Smith       Score: 98.20

# View all students
👉 Enter your choice (1-8): 7

📋 Current Students:
ID: 101   Name: John Doe         Score: 95.50
ID: 102   Name: Jane Smith       Score: 98.20

# Find the topper
👉 Enter your choice (1-8): 3
🏆 Topper: ID: 102   Name: Jane Smith       Score: 98.20

# Exit and save
👉 Enter your choice (1-8): 8
👋 Exiting... Saving your data.
💾 Saved 2 student(s) to 'students.csv'.
```

### `students.csv` File
The data is stored in a clean, comma-separated format in the root directory.

```csv
101,John Doe,95.5
102,Jane Smith,98.2
```

## 📜 License

This project is licensed under the MIT License. See the `LICENSE` file for details.
