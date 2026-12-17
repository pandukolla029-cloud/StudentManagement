import java.util.Scanner;

class StudentManagement {

    static int[] id = new int[50];
    static String[] name = new String[50];
    static int[][] marks = new int[50][3];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    static int search(int sid) {
        for (int i = 0; i < count; i++) {
            if (id[i] == sid)
                return i;
        }
        return -1;
    }

    static void addStudent() {
        if (count == 50) {
            System.out.println("Student limit reached!");
            return;
        }

        System.out.print("Enter ID: ");
        int sid = sc.nextInt();

        if (search(sid) != -1) {
            System.out.println("ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String sname = sc.next();

        int[] temp = new int[3];
        String[] subjects = {"Java", "Python", "DBMS"};

        for (int j = 0; j < 3; j++) {
            System.out.print("Enter " + subjects[j] + " marks: ");
            temp[j] = sc.nextInt();

            if (temp[j] < 0 || temp[j] > 100) {
                System.out.println("Invalid marks!");
                return;
            }
        }

        id[count] = sid;
        name[count] = sname;

        for (int j = 0; j < 3; j++)
            marks[count][j] = temp[j];

        count++;
        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (count == 0) {
            System.out.println("No students found!");
            return;
        }

        for (int i = 0; i < count; i++) {
            int total = 0;
            boolean pass = true;

            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
                if (marks[i][j] < 35)
                    pass = false;
            }

            System.out.println("\nID: " + id[i]);
            System.out.println("Name: " + name[i]);
            System.out.println("Total: " + total);
            System.out.println("Percentage: " + total / 3.0 + "%");
            System.out.println("Result: " + (pass ? "PASS" : "FAIL"));
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();

        int index = search(sid);

        if (index == -1) {
            System.out.println("Student not found!");
        } else {
            System.out.println("ID: " + id[index]);
            System.out.println("Name: " + name[index]);

            for (int j = 0; j < 3; j++)
                System.out.println("Mark " + (j + 1) + ": " + marks[index][j]);
        }
    }

    static void updateMarks() {
        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();

        int index = search(sid);

        if (index == -1) {
            System.out.println("Student not found!");
            return;
        }

        String[] subjects = {"Java", "Python", "DBMS"};
        int[] temp = new int[3];

        for (int j = 0; j < 3; j++) {
            System.out.print("Enter new " + subjects[j] + " marks: ");
            temp[j] = sc.nextInt();

            if (temp[j] < 0 || temp[j] > 100) {
                System.out.println("Invalid marks! Update cancelled.");
                return;
            }
        }

        for (int j = 0; j < 3; j++)
            marks[index][j] = temp[j];

        System.out.println("Marks updated successfully!");
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();

        int index = search(sid);

        if (index == -1) {
            System.out.println("Student not found!");
            return;
        }

        for (int i = index; i < count - 1; i++) {
            id[i] = id[i + 1];
            name[i] = name[i + 1];

            for (int j = 0; j < 3; j++)
                marks[i][j] = marks[i + 1][j];
        }

        count--;
        System.out.println("Student deleted successfully!");
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateMarks(); break;
                case 5: deleteStudent(); break;
                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}