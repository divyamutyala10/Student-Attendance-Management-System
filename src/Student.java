public class Student {

    int studentId;
    String rollNumber;
    String studentName;
    String branch;
    int year;

    public Student(int studentId, String rollNumber,
                   String studentName, String branch, int year) {

        this.studentId = studentId;
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.branch = branch;
        this.year = year;
    }

    public void displayStudent() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + studentName);
        System.out.println("Branch: " + branch);
        System.out.println("Year: " + year);
    }
}
