import java.sql.Connection;
import java.sql.Statement;

public class CreateTables {

    public static void createTables() {

        String patientsTable = "CREATE TABLE IF NOT EXISTS patients ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT,"
                + "surname TEXT,"
                + "age INTEGER,"
                + "gender TEXT,"
                + "phone TEXT"
                + ");";

        String doctorsTable = "CREATE TABLE IF NOT EXISTS doctors ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT,"
                + "surname TEXT,"
                + "department TEXT,"
                + "phone TEXT"
                + ");";

        String appointmentsTable = "CREATE TABLE IF NOT EXISTS appointments ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "patient_name TEXT,"
                + "doctor_name TEXT,"
                + "appointment_date TEXT,"
                + "appointment_time TEXT"
                + ");";

        try {
            Connection conn = DBConnection.connect();
            Statement stmt = conn.createStatement();

            stmt.execute(patientsTable);
            stmt.execute(doctorsTable);
            stmt.execute(appointmentsTable);

            conn.close();

            System.out.println("Tables created successfully.");

        } catch (Exception e) {
            System.out.println("Table creation error: " + e.getMessage());
        }
    }
}