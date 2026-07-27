package Application;

import java.util.List;
import Application.models.*;
import Application.factories.*;
import Application.managers.*;
import Application.strategies.*;
import Application.services.NotificationService;

public class zomato {
    public zomato() {
        initializeRestaurants();
    }

    public void initializeRestaurants() {
        Restaurant restaurant1 = new Restaurant("Punjab Grill", "Kolkata");
        restaurant1.addMenuItem(new MenuItem("P1", "Chole kulche", 120));
        restaurant1.addMenuItem(new MenuItem("P2", "Paneer Tikka", 320));
        restaurant1.addMenuItem(new MenuItem("P3", "Mushroom Masala", 300));

        Restaurant restaurant2 = new Restaurant("Second Wife", "Bihar");
        restaurant2.addMenuItem(new MenuItem("P1", "Butter Naan", 65));
        restaurant2.addMenuItem(new MenuItem("P2", "Gulab Jamun", 45));
        restaurant2.addMenuItem(new MenuItem("P3", "Cheesy garlic Naan", 75));

        Restaurant restaurant3 = new Restaurant("Haldiram", "Delhi");
        restaurant3.addMenuItem(new MenuItem("P1", "Pav-Bhaji", 120));
        restaurant3.addMenuItem(new MenuItem("P2", "Chowmein", 180));
        restaurant3.addMenuItem(new MenuItem("P3", "Vanila Ice-cream", 99));

        RestaurantManager restaurantManager = RestaurantManager.getInstance();
        restaurantManager.addRestaurant(restaurant1);
        restaurantManager.addRestaurant(restaurant2);
        restaurantManager.addRestaurant(restaurant3);
    }

    public List<Restaurant> searcRestaurants(String location) {
        return RestaurantManager.getInstance().searchByLocation(location);
    }

    public void selectRestaurant(User user, Restaurant restaurant) {
        Cart cart = user.getCart();
        cart.setRestaurant(restaurant);
    }

    public void addToCart(User user, String itemCode) {
        Restaurant restaurant = user.getCart().getRestaurant();
        if (restaurant == null) {
            System.out.println("Please select a restaurant first..");
            return;
        }
        for (MenuItem item : restaurant.getItems()) {

        }
    }
}