package Application;

import Application.models.*;
import Application.strategies.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        zomato app = new zomato();

        User user = new User(01, "Riya", "Bhagalpur, Bihar");
        System.out.println("User: " + user.getName() + " is active.");

        List<Restaurant> restaurantList = app.searcRestaurants("Bihar");

        if (restaurantList.isEmpty()) {
            System.out.println("No restaurants found!");
            return;
        }

        System.out.println("Found Restaurant: ");
        for (Restaurant restaurant : restaurantList) {
            System.out.println(" - " + restaurant.getRestaurantName());
        }

        app.selectRestaurant(user, restaurantList.get(0));
        System.out.println("Selected Restaurant: " + restaurantList.get(0).getRestaurantName());

        app.addToCart(user, "P1");
        app.addToCart(user, "P2");
        app.addToCart(user, "P3");

        app.printUserCart(user);

        Order order = app.checkoutNow(user, "Delivery", new UpiPaymentStrategy("riya@axis"));

        app.payForOrder(user, order);
    }
}
