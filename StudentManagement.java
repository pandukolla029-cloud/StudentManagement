import java.util.Scanner;

class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] id = new int[50];
        String[] name = new String[50];
        int[][] marks = new int[50][3];
        int count = 0;

        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if (count == 50) {
                        System.out.println("Student limit reached!");
                        break;
                    }

                    System.out.print("Enter Student ID: ");
                    id[count] = sc.nextInt();

                    System.out.print("Enter Name: ");
                    name[count] = sc.next();

                    String[] subjects = {"Java", "Python", "DBMS"};
                    boolean valid = true;

                    for (int j = 0; j < 3; j++) {
                        System.out.print("Enter " + subjects[j] + " marks: ");
                        marks[count][j] = sc.nextInt();

                        if (marks[count][j] < 0 || marks[count][j] > 100) {
                            valid = false;
                        }
                    }

                    if (!valid) {
                        System.out.println("Invalid marks! Student not added.");
                        break;
                    }

                    count++;
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No students found!");
                    } else {
                        for (int i = 0; i < count; i++) {
                            int total = 0;
                            boolean pass = true;

                            for (int j = 0; j < 3; j++) {
                                total += marks[i][j];

                                if (marks[i][j] < 35) {
                                    pass = false;
                                }
                            }

                            double percentage = total / 3.0;

                            System.out.println("\nStudent ID: " + id[i]);
                            System.out.println("Name: " + name[i]);
                            System.out.println("Total: " + total);
                            System.out.println("Percentage: " + percentage + "%");
                            System.out.println("Result: " +
                                    (pass ? "PASS" : "FAIL"));
                        }
                    }
                    break;

                case 3:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}