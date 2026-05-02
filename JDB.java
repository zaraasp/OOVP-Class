import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDB {
    public static void main(String[] args) {

        // Database URL, username, password
        String url = "jdbc:mysql://localhost:3306/world";
        String username = "root";
        String password = ""; // isi kalau ada password

        // Query
        String query = "SELECT a.ID, a.Name, a.Population " +
                       "FROM city a JOIN country b " +
                       "ON a.CountryCode = b.Code " +
                       "WHERE b.Name = 'India'";

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect ke database
            conn = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to database!");

            // Create statement
            stmt = conn.createStatement();

            // Execute query
            rs = stmt.executeQuery(query);

            int count = 0;

            // Ambil data
            while (rs.next()) {
                int cityID = rs.getInt("ID");
                String cityName = rs.getString("Name");
                int population = rs.getInt("Population");

                System.out.println(
                    "City ID: " + cityID +
                    ", Name: " + cityName +
                    ", Population: " + population
                );

                count++;
            }

            System.out.println("Total records: " + count);

        } catch (Exception e) {
            System.out.println("Error occurred:");
            e.printStackTrace();

        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
                System.out.println("Connection closed.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}