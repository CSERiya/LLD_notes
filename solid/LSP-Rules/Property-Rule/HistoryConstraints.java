// Subclass methods should not be allowed state changes that
// the base class never allowed.

class BankAccount {
    protected double balance;

    public BankAccount(double bal) {
        if (bal < 0)
            throw new IllegalArgumentException("Balance can't be negative");
        balance = bal;
    }

    // History Constraint: withdraw should be allowed
    public void withdraw(double amount) {
        if (balance - amount < 0)
            throw new IllegalArgumentException("Insufficient fund.");
        balance -= amount;
        System.out.println("Amount withdrawn. Current Balnace is: " + balance);
    }
}

class FixedDeposit extends BankAccount {
    public FixedDeposit(double bal) {
        super(bal);
    }

    // LSP break! History constraint broken!
    // Parent class behavior changed: Now withdraw is not allowed.
    // This class will break client code that relies on withdraw.
    @Override
    public void withdraw(double amount) {
        throw new RuntimeException("Withdraw not allowed in Fixed Deposit.");
    }
}

public class HistoryConstraints {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(100);
        acc.withdraw(50);

        BankAccount FixedAcc = new FixedDeposit(100);
        FixedAcc.withdraw(10);
    }
}