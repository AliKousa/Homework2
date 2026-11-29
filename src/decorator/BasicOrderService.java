/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorator;

import java.util.HashMap;
import java.util.Map;
import model.Order;

/**
 *
 * @author HP951
 */
public class BasicOrderService implements OrderService {
    private final Map<Integer, Order> ordersStore = new HashMap<>();

    @Override
    public Order findOrderById(int orderId) {
        System.out.println("[BasicOrderService] Fetching order #" + orderId + " from primary store...");
        return ordersStore.get(orderId);
    }

    @Override
    public void saveOrder(Order order) {
        System.out.println("[BasicOrderService] Saving order #" + order.getOrderId() + " to store...");
        ordersStore.put(order.getOrderId(), order);
    }
}