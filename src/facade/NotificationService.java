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
public class NotificationService {
    public void sendConfirmation(Order order) {
        System.out.println("[NotificationService] Sending order confirmation notification for order #" + order.getOrderId() + ".");
    }
}