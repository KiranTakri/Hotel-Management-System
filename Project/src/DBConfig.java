import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConfig {
    private static final String USER="jdbc:mysql://localhost:3306/hotel_db";
    private static final String ROOT="root";
    private static final String PASS="Dhansingh@637";
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(USER,ROOT,PASS);
    }
}
