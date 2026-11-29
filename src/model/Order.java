/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import state.OrderState;
import state.PendingState;
import strategy.PaymentStrategy;

/**
 *
 * @author HP951
 */
public class Order {
    private final int orderId;
    private final String itemName;
    private final double amount;
    private OrderState state;
    private PaymentStrategy paymentStrategy;

    public Order(int orderId, String itemName, double amount, PaymentStrategy initialStrategy) {
        this.orderId = orderId;
        this.itemName = itemName;
        this.amount = amount;
        this.state = new PendingState();
        this.paymentStrategy = initialStrategy;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getItemName() {
        return itemName;
    }

    public double getAmount() {
        return amount;
    }

    public OrderState getState() {
        return state;
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    // Switch payment strategy at runtime without if/else or switch
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
        System.out.println("[Strategy] Payment method for order #" + orderId + " set to: " + paymentStrategy.getMethodName());
    }

    // Execute payment directly through the selected strategy without if/else or switch
    public void executePaymentStrategy() {
        if (paymentStrategy == null) {
            System.out.println("[Error] No payment method selected for order #" + orderId + ".");
            return;
        }
        paymentStrategy.pay(amount);
    }

    // Delegate state operations to the current state object
    public void pay() {
        state.pay(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    @Override
    public String toString() {
        String method = (paymentStrategy != null) ? paymentStrategy.getMethodName() : "Unspecified";
        return "Order #" + orderId + " | Item: " + itemName + " | Amount: " + amount
                + " | State: " + state.getStateName() + " | Payment Method: " + method;
    }
}