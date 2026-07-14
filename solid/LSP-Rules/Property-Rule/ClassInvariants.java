// Class Invariant of a parent class Object should not be broken by child class Object.
// Hence child class can either maintain or strengthen the invariant but never narrows it down.

class BankAccount {
    protected double balance;

    public BankAccount(double bal) {
        if (bal < 0)
            throw new IllegalArgumentException("Balance can't be negative");
        balance = bal;
    }

    public void withdraw(double amount) {
        if (balance - amount < 0)
            throw new RuntimeException("Insufficient fund");
        balance -= amount;
        System.out.println("Amount withdrwan. Remaining balance is : " + balance);
    }
}

// Breaks invariant: Should not be allowed.
class CheatAccount extends BankAccount {
    public CheatAccount(double b) {
        super(b);
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Amount withdrwan. Remaining balance is : " + balance);
    }
}

public class ClassInvariants {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(0);
        BankAccount chAccount = new CheatAccount(0);

        // acc.withdraw(100);
        chAccount.withdraw(100);
    }
}
