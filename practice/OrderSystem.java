package practice;

import java.util.List;
import java.util.ArrayList;

class User {
    private String id;
    private List<Order> orders;

    public User(String id) {
        this.id = id;
        this.orders = new ArrayList<>();
    }

    public String getUserId(String id) {
        return this.id;
    }

    public void addOrder(Order o) {
        orders.add(o);
    }

    public List<Order> getOrder() {
        return this.orders;
    }
}

class FoodItem {
    private String name;
    private double price;
    private int quantity;

    public FoodItem(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public int getQuantity() {
        return this.quantity;
    }
}

class Order {
    private String id;
    private User user;
    private List<FoodItem> items;

    public Order(String id, User user, List<FoodItem> items) {
        this.id = id;
        this.user = user;
        this.items = items;
    }

    public String getId() {
        return this.id;
    }

    public User getUser() {
        return user;
    }

    public List<FoodItem> getItems() {
        return items;
    }

    public double getTotalCost() {
        double cost = 0;
        for (FoodItem item : items) {
            cost += item.getPrice() * item.getQuantity();
        }
        return cost;
    }
}

class OrderService {
    int counter = 1;

    public Order createOrder(User user, List<FoodItem> items) {
        Order order = new Order("ORD" + counter, user, items);
        user.addOrder(order);
        return order;
    }
}

public class OrderSystem {
    public static void main(String[] args) {
        User user = new User("U1");

        List<FoodItem> items = new ArrayList<>();
        items.add(new FoodItem("Avocardo Toast", 199.0, 1));
        items.add(new FoodItem("Rajma Chawal", 259.55, 1));

        OrderService service = new OrderService();
        Order order = service.createOrder(user, items);

        System.out.println(order.getTotalCost());
    }
}