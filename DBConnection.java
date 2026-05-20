import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection connect() {

        Connection conn = null;

        try {

            conn = DriverManager.getConnection("jdbc:sqlite:hospital.db");

            System.out.println("Database connected successfully.");

        } catch (SQLException e) {

            System.out.println("Database connection error: " + e.getMessage());
        }

        return conn;
    }
}