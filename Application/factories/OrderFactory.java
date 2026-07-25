package Application.factories;

import Application.models.*;
import Application.strategies.*;
import java.util.List;

public interface OrderFactory {
    Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuitems,
            PaymentStrategy paymentstrategy,
            double totalCost, String orderType);
}