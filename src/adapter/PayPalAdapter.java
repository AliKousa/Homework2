/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

/**
 *
 * @author HP951
 */
import strategy.PaymentStrategy;

public class PayPalAdapter implements PaymentStrategy {
    private final ExternalPayPalLib externalPayPalLib;
    private final String currency;

    public PayPalAdapter(ExternalPayPalLib externalPayPalLib, String currency) {
        this.externalPayPalLib = externalPayPalLib;
        this.currency = currency;
    }

    @Override
    public void pay(double amount) {
        externalPayPalLib.makeTransaction(amount, currency);
    }

    @Override
    public String getMethodName() {
        return "PayPal (" + currency + ")";
    }
}