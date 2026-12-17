import java.util.*;
import java.io.*;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " +
            (marks >= 35 ? "PASS" : "FAIL"));
    }
}

class StudentManagement {

    static ArrayList<Student> students = new ArrayList<>();

    static void saveData() {
        try {
            FileWriter fw = new FileWriter("students.txt");

            for (Student s : students) {
                fw.write(s.id + "," + s.name + "," + s.marks + "\n");
            }

            fw.close();
        } catch (IOException e) {
            System.out.println("File error!");
        }
    }

    static void loadData() {
        try {
            File file = new File("students.txt");

            if (!file.exists())
                return;

            Scanner fs = new Scanner(file);

            while (fs.hasNextLine()) {
                String[] data = fs.nextLine().split(",");

                students.add(new Student(
                    Integer.parseInt(data[0]),
                    data[1],
                    Integer.parseInt(data[2])
                ));
            }

            fs.close();
        } catch (Exception e) {
            System.out.println("Error loading data!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadData();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks!");
                        break;
                    }

                    students.add(new Student(id, name, marks));
                    saveData();

                    System.out.println("Student added!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found!");
                    }

                    for (Student s : students) {
                        s.display();
                        System.out.println("----------");
                    }
                    break;

                case 3:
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