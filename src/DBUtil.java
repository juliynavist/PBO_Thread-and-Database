import java.sql.*;

// KONEKSI ke MySQL (XAMPP)
public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/belajar";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}