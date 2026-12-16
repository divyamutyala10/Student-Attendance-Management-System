import java.sql.Connection;

public class DBConnectionTest {
    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                System.out.println("Java and MySQL connected successfully!");
            }
        } catch (Exception e) {
            System.out.println("Connection test failed.");
            e.printStackTrace();
        }
    }
}
