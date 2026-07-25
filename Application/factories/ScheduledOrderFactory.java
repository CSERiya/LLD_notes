package Application.factories;

import Application.models.*;
import Application.strategies.*;
import java.util.List;

public class ScheduledOrderFactory implements OrderFactory {
    private String schedulTime;

    public ScheduledOrderFactory(String scheduleTime) {
        this.schedulTime = scheduleTime;
    }

    @Override
    public Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuItems,
            PaymentStrategy paymentstrategy, double totalCost, String orderType) {

        Order order = null;

        if (orderType.equals("Delivery")) {
            DeliverOrder deliverOrder = new DeliverOrder();
            deliverOrder.setUserAddress(user.getAddress());
            order = deliverOrder;
        } else {
            PickupOrder pickupOrder = new PickupOrder();
            pickupOrder.setRestaurantAddress(restaurant.getlocation());
            order = pickupOrder;
        }

        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setItems(menuItems);
        order.setPaymentStrategy(paymentstrategy);
        order.setScheduled(schedulTime);
        order.setTotal(totalCost);
        return order;
    }
}
