package Application.models;

import java.util.*;
import Application.strategies.*;

public abstract class Order {
    private static int nextOrderId = 0;

    protected int orderId;
    protected Restaurant restaurant;
    protected List<MenuItem> items = new ArrayList<>();
    protected User user;
    protected PaymentStrategy paymentstrategy;
    protected double total;
    protected String scheduled;

    public Order() {
        this.orderId = ++nextOrderId;
        this.user = null;
        this.restaurant = null;
        this.total = 0.0;
        this.paymentstrategy = null;
        this.scheduled = "";
    }

    public boolean processPayment() {
        if (paymentstrategy != null) {
            paymentstrategy.pay(total);
            return true;
        } else {
            System.out.println("Please choose a payment mode first");
            return false;
        }
    }

    public abstract String getType();

    public void setUser(User u) {
        user = u;
    }

    public int getOrderId() {
        return orderId;
    }

    public User getUser() {
        return user;
    }

    public void setRestaurant(Restaurant res) {
        restaurant = res;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setItems(List<MenuItem> its) {
        items = its;
        total = 0;
        for (MenuItem it : items) {
            total += it.getPrice();
        }
        System.out.println("check");
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void setPaymentStrategy(PaymentStrategy ps) {
        paymentstrategy = ps;
    }

    public void setScheduled(String sch) {
        scheduled = sch;
    }

    public String getScheduled() {
        return scheduled;
    }

    public void setTotal(double tot) {
        this.total = tot;
    }

    public double getTotal() {
        return total;
    }
}