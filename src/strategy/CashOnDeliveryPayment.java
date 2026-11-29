package strategy;

public class CashOnDeliveryPayment implements PaymentStrategy {
    private final String deliveryAddress;

    public CashOnDeliveryPayment(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[Strategy - COD] Amount " + amount + " will be collected in cash upon delivery at address: " + deliveryAddress + ".");
    }

    @Override
    public String getMethodName() {
        return "Cash On Delivery";
    }
}