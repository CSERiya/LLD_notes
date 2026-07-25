package Application.strategies;

public class CreditCardPaymentSTrategy implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPaymentSTrategy(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using Credit Card (" + cardNumber + ")");
    }
}
