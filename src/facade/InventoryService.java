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
public class InventoryService {
    public boolean checkAndReserve(Order order) {
        System.out.println("[InventoryService] Checking availability and reserving item '" + order.getItemName() + "' for order #" + order.getOrderId() + ".");
        return true;
    }
}