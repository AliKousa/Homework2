package state;

import model.Order;

public class PaidState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("[Transition Error] Order #" + order.getOrderId() + " is already paid (Paid).");
    }

    @Override
    public void ship(Order order) {
        System.out.println("[State] Order #" + order.getOrderId() + " has been shipped successfully.");
        order.setState(new ShippedState());
    }

    @Override
    public void deliver(Order order) {
        System.out.println("[Transition Error] Cannot deliver Order #" + order.getOrderId() + " before shipping it (Shipped).");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("[State] Order #" + order.getOrderId() + " cancelled after payment (a refund will be processed).");
        order.setState(new CancelledState());
    }

    @Override
    public String getStateName() {
        return "Paid";
    }
}