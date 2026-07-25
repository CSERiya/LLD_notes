package Application.strategies;

public class NetBankingPaymentStrategy implements PaymentStrategy {
    private String bankAcc;

    public NetBankingPaymentStrategy(String bankAcc) {
        this.bankAcc = bankAcc;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using acc ( " + bankAcc + ")");
    }
}
