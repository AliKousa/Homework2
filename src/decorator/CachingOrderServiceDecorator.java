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
public class CachingOrderServiceDecorator extends OrderServiceDecorator {
    private final Map<Integer, Order> cache = new HashMap<>();

    public CachingOrderServiceDecorator(OrderService wrappedService) {
        super(wrappedService);
    }

    @Override
    public Order findOrderById(int orderId) {
        if (cache.containsKey(orderId)) {
            System.out.println("[CACHE HIT] Returning order #" + orderId + " directly from cache.");
            return cache.get(orderId);
        }
        System.out.println("[CACHE MISS] Order #" + orderId + " not found in cache.");
        Order order = super.findOrderById(orderId);
        if (order != null) {
            cache.put(orderId, order);
        }
        return order;
    }

    @Override
    public void saveOrder(Order order) {
        super.saveOrder(order);
        cache.put(order.getOrderId(), order);
        System.out.println("[CACHE] Updating cache for order #" + order.getOrderId() + ".");
    }
}