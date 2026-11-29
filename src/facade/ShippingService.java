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
public class ShippingService {
    public void arrangeShipment(Order order) {
        System.out.println("[ShippingService] Arranging shipment for order #" + order.getOrderId() + ".");
    }
}