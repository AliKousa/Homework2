/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorator;

import model.Order;

/**
 *
 * @author HP951
 */
public class LoggingOrderServiceDecorator extends OrderServiceDecorator {

    public LoggingOrderServiceDecorator(OrderService wrappedService) {
        super(wrappedService);
    }

    @Override
    public Order findOrderById(int orderId) {
        System.out.println("[LOG] Calling findOrderById for order #" + orderId);
        Order result = super.findOrderById(orderId);
        System.out.println("[LOG] Finished findOrderById for order #" + orderId);
        return result;
    }

    @Override
    public void saveOrder(Order order) {
        System.out.println("[LOG] Calling saveOrder for order #" + order.getOrderId() + " (State: " + order.getState().getStateName() + ")");
        super.saveOrder(order);
        System.out.println("[LOG] Order #" + order.getOrderId() + " saved successfully.");
    }
}