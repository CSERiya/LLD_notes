package Application.models;

import java.awt.MenuItem;
import java.util.*;

public class Restaurant {
    private static int nextRestaurantId = 0;
    private int restaurantId;
    private String name;
    private String location;
    private List<MenuItem> menu = new ArrayList<>();

    public Restaurant(int restaurantId, String name, String location) {
        this.restaurantId = ++nextRestaurantId;
        this.name = name;
        this.location = location;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantName(String n) {
        name = n;
    }

    public String getRestaurantName() {
        return name;
    }

    public void setlocation(String loc) {
        location = loc;
    }

    public String getlocation() {
        return location;
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    public List<MenuItem> getItems() {
        return menu;
    }
}
