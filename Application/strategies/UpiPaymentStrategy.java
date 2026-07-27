package Application.strategies;

public class UpiPaymentStrategy implements PaymentStrategy {
    private String mobileNum;

    public UpiPaymentStrategy(String mobileNum) {
        this.mobileNum = mobileNum;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI (" + mobileNum + ")");
    }
}
