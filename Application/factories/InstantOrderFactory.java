package Application.factories;

import Application.models.*;
import Application.strategies.*;
import Application.utils.*;
import java.util.List;

public class InstantOrderFactory implements OrderFactory {
    @Override
    public Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuitems,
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
        order.setItems(menuitems);
        order.setPaymentStrategy(paymentstrategy);
        order.setScheduled(TimeUtils.getCurrentTime());
        order.setTotal(totalCost);
        return order;
    }
}
