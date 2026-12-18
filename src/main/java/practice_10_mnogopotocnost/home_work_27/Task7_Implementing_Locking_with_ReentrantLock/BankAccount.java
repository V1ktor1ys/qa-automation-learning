package practice_10_mnogopotocnost.home_work_27.Task7_Implementing_Locking_with_ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {

    private double balance;
    private final String accountName;
    private static final ReentrantLock lock = new ReentrantLock();

    public BankAccount(String accountName, double balance) {
        this.accountName = accountName;
        this.balance = balance;
    }

    public void transfer(BankAccount bankAccount, double amount) {
        lock.lock();

        balance -= amount;
        bankAccount.balance += amount;

        System.out.println("[" + Thread.currentThread().getName() + "] " + getAccountName() + " is transferring: "
                + amount + " to the " + bankAccount.getAccountName());

        lock.unlock();
    }

    public double getBalance() {
        return this.balance;
    }

    public String getAccountName() {
        return this.accountName;
    }
}
