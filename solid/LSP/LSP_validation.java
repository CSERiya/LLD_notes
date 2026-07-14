package solid.LSP;

import java.util.ArrayList;
import java.util.List;

interface nonWithdrawableAcc {
    public void deposit(double amount);
}

interface withdrawableAcc extends nonWithdrawableAcc {
    public void withdraw(double amount);
}

class SavingsAcc implements withdrawableAcc {
    private double balance;

    public SavingsAcc() {
        balance = 0;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " in Savings Account. New Balance: " + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " from Savings Account. New Balance: " + balance);
        } else {
            System.out.println("Insufficient funds in Savings Account!");
        }
    }
}

class CurrentAcc implements withdrawableAcc {
    private double balance;

    public CurrentAcc() {
        balance = 0;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " in Current Account. New Balance: " + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " from Current Account. New Balance: " + balance);
        } else {
            System.out.println("Insufficient funds in Current Account!");
        }
    }
}

class FixedTermAcc implements nonWithdrawableAcc {
    private double balance;

    public FixedTermAcc() {
        balance = 0;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " in Fixed Term Account. New Balance: " + balance);
    }
}

class BankClient {
    private List<nonWithdrawableAcc> nonWithdrawableaccounts;
    private List<withdrawableAcc> withdrawableaccounts;

    public BankClient(List<nonWithdrawableAcc> nonWithdrawableaccounts, List<withdrawableAcc> withdrawableaccounts) {
        this.nonWithdrawableaccounts = nonWithdrawableaccounts;
        this.withdrawableaccounts = withdrawableaccounts;
    }

    public void processTransactions() {
        for (nonWithdrawableAcc acc : nonWithdrawableaccounts) {
            acc.deposit(5000);
        }

        for (withdrawableAcc acc : withdrawableaccounts) {
            acc.deposit(1000);
            acc.withdraw(500);
        }
    }
}

public class LSP_validation {

    public static void main(String[] args) {
        List<nonWithdrawableAcc> nonWithdrawableAccs = new ArrayList<>();
        nonWithdrawableAccs.add(new FixedTermAcc());

        List<withdrawableAcc> withdrawableAccs = new ArrayList<>();
        withdrawableAccs.add(new SavingsAcc());
        withdrawableAccs.add(new CurrentAcc());

        BankClient client = new BankClient(nonWithdrawableAccs, withdrawableAccs);
        client.processTransactions();
    }
}
