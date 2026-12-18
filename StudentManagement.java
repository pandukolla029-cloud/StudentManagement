import java.util.*;
import java.io.*;

class Student {
    int id, marks;
    String name;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("\nID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " +
            (marks >= 35 ? "PASS" : "FAIL"));
    }
}

class StudentManagement {
static boolean login() {
    int attempts = 3;

    while (attempts > 0) {
        System.out.print("Enter username: ");
        String username = sc.next();

        System.out.print("Enter password: ");
        String password = sc.next();

        if (username.equals("admin") &&
            password.equals("1234")) {
            System.out.println("Login successful!");
            return true;
        }

        attempts--;
        System.out.println("Invalid login!");
    }

    System.out.println("Access denied!");
    return false;
}

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static int search(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == id)
                return i;
        }
        return -1;
    }

    static void saveData() {
        try (FileWriter fw = new FileWriter("students.txt")) {
            for (Student s : students) {
                fw.write(s.id + "," + s.name + "," +
                         s.marks + "\n");
            }
        } catch (IOException e) {
            System.out.println("File saving error!");
        }
    }

    static void loadData() {
        try (BufferedReader br =
                 new BufferedReader(new FileReader("students.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length != 3)
                    continue;

                int id = Integer.parseInt(data[0]);
                int marks = Integer.parseInt(data[2]);

                if (marks >= 0 && marks <= 100 && search(id) == -1) {
                    students.add(new Student(id, data[1], marks));
                }
            }
        } catch (FileNotFoundException e) {
            // First run: file does not exist yet.
        } catch (Exception e) {
            System.out.println("Error loading student data!");
        }
    }

    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        if (search(id) != -1) {
            System.out.println("ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        students.add(new Student(id, name, marks));
        saveData();

        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        int index = search(id);

        if (index == -1)
            System.out.println("Student not found!");
        else
            students.get(index).display();
    }
static void generateReport() {

    System.out.print("Enter Student ID: ");
    int id = sc.nextInt();

    int index = search(id);

    if (index == -1) {
        System.out.println("Student not found!");
        return;
    }

    Student s = students.get(index);

    double percentage = s.marks;

    String grade;

    if (percentage >= 90)
        grade = "A";
    else if (percentage >= 80)
        grade = "B";
    else if (percentage >= 70)
        grade = "C";
    else if (percentage >= 60)
        grade = "D";
    else if (percentage >= 35)
        grade = "E";
    else
        grade = "F";

    System.out.println("\n===== STUDENT REPORT CARD =====");
    System.out.println("Student ID: " + s.id);
    System.out.println("Student Name: " + s.name);
    System.out.println("Marks: " + s.marks + "/100");
    System.out.println("Percentage: " + percentage + "%");
    System.out.println("Grade: " + grade);
    System.out.println("Result: " +
        (s.marks >= 35 ? "PASS" : "FAIL"));
}

    static void updateMarks() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        int index = search(id);

        if (index == -1) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter new marks: ");
        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        students.get(index).marks = marks;
        saveData();

        System.out.println("Marks updated successfully!");
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        int index = search(id);

        if (index == -1) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(index);
        saveData();

        System.out.println("Student deleted successfully!");
    }

    public static void main(String[] args) {

if (!login()) {
    return;
}
        loadData();

        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Generate Student Report");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateMarks(); break;
                case 5: deleteStudent(); break;

                case 6: generateReport(); break;

                case 7:
                    saveData();
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}