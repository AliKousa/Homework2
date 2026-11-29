/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package facade;

import model.Order;

/**
 *
 * @author HP951
 */
public class CheckoutFacade {
    private final InventoryService inventoryService;
    private final ShippingService shippingService;
    private final NotificationService notificationService;

    public CheckoutFacade() {
        this.inventoryService = new InventoryService();
        this.shippingService = new ShippingService();
        this.notificationService = new NotificationService();
    }

    // Single method coordinating inventory check, payment, shipping, notification, and state update
    public void placeOrder(Order order) {
        System.out.println("\n--- Starting Checkout for Order #" + order.getOrderId() + " ---");
        boolean available = inventoryService.checkAndReserve(order);
        if (!available) {
            System.out.println("[CheckoutFacade] Failed to complete order due to insufficient stock.");
            return;
        }

        order.executePaymentStrategy();
        order.pay(); // Transitions from Pending to Paid if allowed
        shippingService.arrangeShipment(order);
        notificationService.sendConfirmation(order);
        System.out.println("--- Checkout completed successfully | Current State: " + order.getState().getStateName() + " ---\n");
    }
}