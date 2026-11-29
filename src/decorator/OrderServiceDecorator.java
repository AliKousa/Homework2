/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorator;

/**
 *
 * @author HP951
 */

import model.Order;

public abstract class OrderServiceDecorator implements OrderService {
    protected final OrderService wrappedService;

    public OrderServiceDecorator(OrderService wrappedService) {
        this.wrappedService = wrappedService;
    }

    @Override
    public Order findOrderById(int orderId) {
        return wrappedService.findOrderById(orderId);
    }

    @Override
    public void saveOrder(Order order) {
        wrappedService.saveOrder(order);
    }
}