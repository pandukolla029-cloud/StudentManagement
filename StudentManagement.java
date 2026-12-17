import java.util.Scanner;

class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nStudent " + i);

            System.out.print("Enter name: ");
            String name = sc.next();

            System.out.print("Enter Java marks: ");
            int java = sc.nextInt();

            System.out.print("Enter Python marks: ");
            int python = sc.nextInt();

            System.out.print("Enter DBMS marks: ");
            int dbms = sc.nextInt();

            if (java < 0 || java > 100 ||
                python < 0 || python > 100 ||
                dbms < 0 || dbms > 100) {
                System.out.println("Invalid marks!");
                continue;
            }

            int total = java + python + dbms;
            double percentage = total / 3.0;

            System.out.println("\nName: " + name);
            System.out.println("Total: " + total);
            System.out.println("Percentage: " + percentage);

            if (java >= 35 && python >= 35 && dbms >= 35)
                System.out.println("Result: PASS");
            else
                System.out.println("Result: FAIL");
        }

        sc.close();
    }
}