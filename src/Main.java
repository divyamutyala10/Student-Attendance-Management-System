import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n================================");
            System.out.println(" STUDENT ATTENDANCE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. View Attendance Records");
            System.out.println("5. Calculate Attendance Percentage");
            System.out.println("6. Search Student by Roll Number");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Roll Number: ");
                String roll = sc.nextLine();

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Branch: ");
                String branch = sc.nextLine();

                System.out.print("Enter Year: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid year! Please enter a number.");
                    sc.nextLine();
                    continue;
                }

                int year = sc.nextInt();
                sc.nextLine();

                if (roll.isBlank() || name.isBlank() || branch.isBlank()) {
                    System.out.println("Fields cannot be empty!");
                    continue;
                }

                if (year < 1 || year > 4) {
                    System.out.println("Invalid year! Enter a year between 1 and 4.");
                    continue;
                }

                dao.addStudent(roll, name, branch, year);

            } else if (choice == 2) {

                dao.viewStudents();

            } else if (choice == 3) {

                System.out.print("Enter Student ID: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid Student ID!");
                    sc.nextLine();
                    continue;
                }

                int id = sc.nextInt();

                if (id <= 0) {
                    System.out.println("Student ID must be positive.");
                    continue;
                }

                System.out.println("1. Present");
                System.out.println("2. Absent");
                System.out.print("Choose Attendance Status: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid attendance choice!");
                    sc.nextLine();
                    continue;
                }

                int statusChoice = sc.nextInt();
                sc.nextLine();

                if (statusChoice == 1) {
                    dao.markAttendance(id, "Present");
                } else if (statusChoice == 2) {
                    dao.markAttendance(id, "Absent");
                } else {
                    System.out.println("Invalid attendance choice.");
                }

            } else if (choice == 4) {

                dao.viewAttendance();

            } else if (choice == 5) {

                System.out.print("Enter Student ID: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid Student ID!");
                    sc.nextLine();
                    continue;
                }

                int id = sc.nextInt();
                sc.nextLine();

                if (id <= 0) {
                    System.out.println("Student ID must be positive.");
                    continue;
                }

                dao.calculatePercentage(id);

            } else if (choice == 6) {

                System.out.print("Enter Roll Number: ");
                String roll = sc.nextLine();

                if (roll.isBlank()) {
                    System.out.println("Roll Number cannot be empty!");
                    continue;
                }

                dao.searchStudent(roll);

            } else if (choice == 7) {

                System.out.println("Thank you for using Student Attendance Management System!");
                break;

            } else {

                System.out.println("Invalid choice. Please select 1 to 7.");
            }
        }

        sc.close();
    }
}
