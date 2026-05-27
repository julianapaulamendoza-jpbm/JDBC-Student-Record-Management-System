import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            try {
                // Matches your exact pgAdmin schema columns!
                String createTableSQL = "CREATE TABLE IF NOT EXISTS students (" +
                        "id SERIAL PRIMARY KEY, " +
                        "name VARCHAR(100), " +
                        "course VARCHAR(50), " +
                        "year_level VARCHAR(50));";

                Statement statement = conn.createStatement();
                statement.execute(createTableSQL);
                System.out.println("* Table 'students' verified/created in database. *");

                statement.close();
                conn.close();

            } catch (SQLException e) {
                System.out.println("Error executing SQL statements.");
                e.printStackTrace();
            }
        }
    }
}