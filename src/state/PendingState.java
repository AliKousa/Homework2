/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package state;

import model.Order;

/**
 *
 * @author HP951
 */
public class PendingState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("[State] Payment confirmed for Order #" + order.getOrderId() + ".");
        order.setState(new PaidState());
    }

    @Override
    public void ship(Order order) {
        System.out.println("[Transition Error] Cannot ship Order #" + order.getOrderId() + " while it is still Pending (must be paid first).");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("[Transition Error] Cannot deliver Order #" + order.getOrderId() + " while it is Pending.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("[State] Order #" + order.getOrderId() + " cancelled while Pending.");
        order.setState(new CancelledState());
    }

    @Override
    public String getStateName() {
        return "Pending";
    }
}