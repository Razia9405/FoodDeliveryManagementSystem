package cm.version2;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class OrderDAO {
    Connection connection = null;
    public void placeOrder(String customerName, String foodItem, int quantity, double amount) {
        connection = ConnectionManager.getConnection();
        String query = "INSERT INTO orders(customer_name, food_item, quantity, amount, status) VALUES(?,?,?,?,?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, customerName);
            statement.setString(2, foodItem);
            statement.setInt(3, quantity);
            statement.setDouble(4, amount);
            statement.setString(5, "Pending");
            int count = statement.executeUpdate();
            if (count != 0) {
                connection.commit();
                System.out.println("Order Placed Successfully...");
            } else {
                connection.rollback();
                System.out.println("Failed to Place Order...");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void viewAllOrders() {
        connection = ConnectionManager.getConnection();
        try {
            connection.setAutoCommit(true);
            String query = "SELECT * FROM orders";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet set = statement.executeQuery();
            while (set.next()) {
                System.out.println(
                        set.getInt("order_id") + " "
                        + set.getString("customer_name") + " "
                        + set.getString("food_item") + " "
                        + set.getInt("quantity") + " "
                        + set.getDouble("amount") + " "
                        + set.getString("status"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void searchOrder(int orderId) {
        connection = ConnectionManager.getConnection();
        try {
            connection.setAutoCommit(true);
            String query = "SELECT * FROM orders WHERE order_id=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, orderId);
            ResultSet set = statement.executeQuery();
            if (set.next()) {
                System.out.println(
                        set.getInt("order_id") + " "
                        + set.getString("customer_name") + " "
                        + set.getString("food_item") + " "
                        + set.getInt("quantity") + " "
                        + set.getDouble("amount") + " "
                        + set.getString("status"));
            } else {
                System.out.println("Order Not Found...");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateAmount(int orderId, double amount) {
        connection = ConnectionManager.getConnection();
        String query = "UPDATE orders SET amount=? WHERE order_id=?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setDouble(1, amount);
            statement.setInt(2, orderId);
            int count = statement.executeUpdate();
            if (count != 0) {
                connection.commit();
                System.out.println("Amount Updated Successfully...");
            } else {
                connection.rollback();
                System.out.println("Update Failed...");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateStatus(int orderId, String status) {
        connection = ConnectionManager.getConnection();
        String query = "UPDATE orders SET status=? WHERE order_id=?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, status);
            statement.setInt(2, orderId);
            int count = statement.executeUpdate();
            if (count != 0) {
                connection.commit();
                System.out.println("Status Updated Successfully...");
            } else {
                connection.rollback();
                System.out.println("Update Failed...");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void cancelOrder(int orderId) {
        connection = ConnectionManager.getConnection();
        String query = "DELETE FROM orders WHERE order_id=?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, orderId);
            int count = statement.executeUpdate();
            if (count != 0) {
                connection.commit();
                System.out.println("Order Cancelled Successfully...");
            } else {
                connection.rollback();
                System.out.println("Order Not Found...");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}