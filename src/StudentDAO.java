import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

public class StudentDAO {

    // ADD STUDENT
    public void addStudent(String rollNumber, String name,
                           String branch, int year) {

        String query = "INSERT INTO Students "
                     + "(roll_number, student_name, branch, year) "
                     + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, rollNumber);
            ps.setString(2, name);
            ps.setString(3, branch);
            ps.setInt(4, year);

            ps.executeUpdate();

            System.out.println("Student added successfully!");

        } catch (Exception e) {
            System.out.println("Unable to add student.");
            e.printStackTrace();
        }
    }

    // VIEW STUDENTS
    public void viewStudents() {

        String query = "SELECT * FROM Students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\n--- STUDENT DETAILS ---");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("student_id"));
                System.out.println("Roll Number: " + rs.getString("roll_number"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Branch: " + rs.getString("branch"));
                System.out.println("Year: " + rs.getInt("year"));
                System.out.println("----------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // MARK ATTENDANCE
    public void markAttendance(int studentId, String status) {

        String query = "INSERT INTO Attendance "
                     + "(student_id, attendance_date, status) "
                     + "VALUES (?, CURDATE(), ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, studentId);
            ps.setString(2, status);

            ps.executeUpdate();

            System.out.println("Attendance marked successfully!");

        } catch (java.sql.SQLIntegrityConstraintViolationException e) {
            System.out.println("Attendance already marked for this student today.");

        } catch (Exception e) {
            System.out.println("Unable to mark attendance. Please try again.");
        }
    }

    // VIEW ATTENDANCE
    public void viewAttendance() {

        String query = "SELECT s.roll_number, s.student_name, "
                     + "a.attendance_date, a.status "
                     + "FROM Students s "
                     + "JOIN Attendance a "
                     + "ON s.student_id = a.student_id "
                     + "ORDER BY a.attendance_date DESC";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\n--- ATTENDANCE RECORDS ---");

            while (rs.next()) {
                System.out.println("Roll Number: " + rs.getString("roll_number"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Date: " + rs.getDate("attendance_date"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("-------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // CALCULATE ATTENDANCE PERCENTAGE
    public void calculatePercentage(int studentId) {

        String query = "SELECT "
                     + "COUNT(*) AS total, "
                     + "SUM(CASE WHEN status = 'Present' "
                     + "THEN 1 ELSE 0 END) AS present "
                     + "FROM Attendance WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total");
                int present = rs.getInt("present");

                if (total > 0) {
                    double percentage = (present * 100.0) / total;

                    System.out.println("Total Classes: " + total);
                    System.out.println("Present: " + present);
                    System.out.println("Attendance Percentage: "
                                       + percentage + "%");
                } else {
                    System.out.println("No attendance records found.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEARCH STUDENT BY ROLL NUMBER
    public void searchStudent(String rollNumber) {

        String query = "SELECT * FROM Students WHERE roll_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, rollNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n--- STUDENT FOUND ---");
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Roll Number: " + rs.getString("roll_number"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Branch: " + rs.getString("branch"));
                System.out.println("Year: " + rs.getInt("year"));

            } else {

                System.out.println("Student not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
