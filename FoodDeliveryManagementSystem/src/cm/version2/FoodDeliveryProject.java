package cm.version2;
import java.util.Scanner;
public class FoodDeliveryProject {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int choice;
        OrderDAO dao = new OrderDAO();
        while (true) {
            System.out.println("\n****************************************");
            System.out.println("******** FOOD DELIVERY SYSTEM **********");
            System.out.println("****************************************");
            System.out.println("1. Place Order");
            System.out.println("2. View All Orders");
            System.out.println("3. Search Order");
            System.out.println("4. Update Order Amount");
            System.out.println("5. Update Delivery Status");
            System.out.println("6. Cancel Order");
            System.out.println("7. Exit");
            System.out.println("****************************************");
            System.out.print("Enter your choice: ");
            choice = obj.nextInt();
            switch (choice) {
            case 1:
                System.out.print("Enter Customer Name: ");
                String customerName = obj.next();
                System.out.print("Enter Food Item: ");
                String foodItem = obj.next();
                System.out.print("Enter Quantity: ");
                int quantity = obj.nextInt();
                System.out.print("Enter Total Amount: ");
                double amount = obj.nextDouble();
                dao.placeOrder(customerName, foodItem, quantity, amount);
                break;
            case 2:
                dao.viewAllOrders();
                break;
            case 3:
                System.out.print("Enter Order ID: ");
                int orderId = obj.nextInt();
                dao.searchOrder(orderId);
                break;
            case 4:
                System.out.print("Enter Order ID: ");
                orderId = obj.nextInt();
                System.out.print("Enter New Amount: ");
                amount = obj.nextDouble();
                dao.updateAmount(orderId, amount);
                break;
            case 5:
                System.out.print("Enter Order ID: ");
                orderId = obj.nextInt();
                System.out.print("Enter Delivery Status: ");
                String status = obj.next();
                dao.updateStatus(orderId, status);
                break;
            case 6:
                System.out.print("Enter Order ID: ");
                orderId = obj.nextInt();
                dao.cancelOrder(orderId);
                break;
            case 7:
                System.out.println("Thank you for using Food Delivery System!");
                obj.close();
                System.exit(0);
            default:
                System.out.println("Invalid Choice!");
            }
        }
    }
}