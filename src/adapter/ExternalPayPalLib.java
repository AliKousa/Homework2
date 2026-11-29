/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

/**
 *
 * @author HP951
 */

// مكتبة خارجية لا يجوز تعديلها
public class ExternalPayPalLib {
    public void makeTransaction(double value, String currency) {
        System.out.println("[ExternalPayPalLib] Executing PayPal transaction: " + value + " " + currency);
    }
}