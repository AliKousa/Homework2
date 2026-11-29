package state;

import model.Order;

public class ShippedState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("[Transition Error] Order #" + order.getOrderId() + " is already paid and shipped.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("[Transition Error] Order #" + order.getOrderId() + " has already been shipped.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("[State] Order #" + order.getOrderId() + " has been delivered to the customer successfully.");
        order.setState(new DeliveredState());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("[Transition Error] Cannot cancel Order #" + order.getOrderId() + " after it has been shipped (Shipped).");
    }

    @Override
    public String getStateName() {
        return "Shipped";
    }
}