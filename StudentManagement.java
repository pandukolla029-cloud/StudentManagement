import java.util.Scanner;

class StudentManagement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = new String[50];
        int[] marks = new int[50];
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

                    System.out.print("Enter name: ");
                    names[count] = sc.next();

                    System.out.print("Enter marks: ");
                    marks[count] = sc.nextInt();

                    if (marks[count] < 0 || marks[count] > 100) {
                        System.out.println("Invalid marks!");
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
                            System.out.println("\nName: " + names[i]);
                            System.out.println("Marks: " + marks[i]);

                            if (marks[i] >= 35)
                                System.out.println("Result: PASS");
                            else
                                System.out.println("Result: FAIL");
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