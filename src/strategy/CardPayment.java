package strategy;

public class CardPayment implements PaymentStrategy {
    private final String maskedCardNumber;

    public CardPayment(String maskedCardNumber) {
        this.maskedCardNumber = maskedCardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[Strategy - Card] Charged " + amount + " via Card Payment (" + maskedCardNumber + ").");
    }

    @Override
    public String getMethodName() {
        return "Card Payment";
    }
}