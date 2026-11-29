package state;

import model.Order;

public class DeliveredState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("[Transition Error] Order #" + order.getOrderId() + " is already completed and delivered.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("[Transition Error] Cannot ship an order that has already been Delivered.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("[Transition Error] Order #" + order.getOrderId() + " has already been delivered.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("[Transition Error] Cannot cancel an order that has already been Delivered.");
    }

    @Override
    public String getStateName() {
        return "Delivered";
    }
}