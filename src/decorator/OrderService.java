/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package decorator;

/**
 *
 * @author HP951
 */

import model.Order;

public interface OrderService {
    Order findOrderById(int orderId);
    void saveOrder(Order order);
}