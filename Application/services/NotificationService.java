package Application.services;

import Application.models.*;
import java.util.List;

public class NotificationService {
    public static void notify(Order order) {
        System.out.println("\nNotification: New " + order.getType() + " order placed!");
        System.out.println("---------------------------------------------");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getUser().getName());
        System.out.println("Restaurant: " + order.getRestaurant().getRestaurantName());
        System.out.println("Items Ordered:");

        List<MenuItem> items = order.getItems();
        for (MenuItem it : items) {
            System.out.println("  - " + it.getName() + " (Rs." + it.getPrice() + ")");
        }

        System.out.println("Total: Rs." + order.getTotal());
        System.out.println("Scheduled For: " + order.getScheduled());
        System.out.println("Payment Done");
        System.out.println("---------------------------------------------");
    }
}
