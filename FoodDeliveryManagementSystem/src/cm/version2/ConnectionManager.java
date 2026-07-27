package cm.version2;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ConnectionManager {
    private static final String URL = "jdbc:mysql://localhost:3306/food_delivery_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";
    public static Connection connection = null;
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                connection.setAutoCommit(false);
            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver class not found. Please check the MySQL Connector JAR file.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed! Please check the URL, username, password, or database.");
            e.printStackTrace();
        }
        return connection;
    }
}