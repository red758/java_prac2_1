import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class UserCrudApp {

    private static final String URL = "jdbc:mysql://localhost:3306/red";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {

        createUser("Aarav Sharma", "aarav@example.com");
        createUser("Priya Patel", "priya@example.com");

        System.out.println("\n--- All Users ---");
        readUsers();

        updateUserEmail(1, "aarav.new@example.com");

        deleteUser(2);

        readUsers();
    }

    public static void createUser(String name, String email) {
        String sql = "INSERT INTO users (name, email) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);

            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Inserted " + rowsAffected + " user(s): " + name);

        } catch (SQLException e) {
            System.err.println("Insert failed: " + e.getMessage());
        }
    }

    public static void readUsers() {
        String sql = "SELECT id, name, email FROM users";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                System.out.printf("ID: %d | Name: %s | Email: %s%n", id, name, email);
            }

        } catch (SQLException e) {
            System.err.println("Read failed: " + e.getMessage());
        }
    }

    public static void updateUserEmail(int id, String newEmail) {
        String sql = "UPDATE users SET email = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newEmail);
            pstmt.setInt(2, id);

            int rowsAffected = pstmt.executeUpdate();
            System.out.println("\nUpdated " + rowsAffected + " user(s) with ID: " + id);

        } catch (SQLException e) {
            System.err.println("Update failed: " + e.getMessage());
        }
    }

    public static void deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " user(s) with ID: " + id);

        } catch (SQLException e) {
            System.err.println("Delete failed: " + e.getMessage());
        }
    }
}
