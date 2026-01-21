import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            // This will only work if the .jar file is selected correctly
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            String url = "jdbc:mysql://localhost:3306/cafebarsystem";
            Connection con = DriverManager.getConnection(url, "root", "");
            
            System.out.println("Connection Success: Database is ready.");
            return con;
        } catch (ClassNotFoundException e) {
            System.out.println("Driver Error: You selected a folder, not a JAR file!");
            return null;
        } catch (SQLException e) {
            System.out.println("SQL Error: Start MySQL in XAMPP!");
            return null;
        }
    }
}