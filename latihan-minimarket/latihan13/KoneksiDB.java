import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    private static final String URL = "jdbc:mysql://localhost:3306/db_minimarket";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Sesuai Class Diagram: + getConnection() : Connection
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Koneksi database berhasil.");
            return conn;
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Koneksi database gagal: " + e.getMessage());
            System.out.println("Program tetap berjalan tanpa database (mode demo).");
            return null;
        }
    }
}
