package practice_10_mnogopotocnost.home_work_27.Task7_Implementing_Locking_with_ReentrantLock;

public class Task7 {
    static void main(String[] args) throws InterruptedException {

        BankAccount bankAccount1 = new BankAccount("BankAccount1", 100);
        BankAccount bankAccount2 = new BankAccount("BankAccount2", 200);

        Thread t1 = new Thread(() -> bankAccount1.transfer(bankAccount2, 10));
        Thread t2 = new Thread(() -> bankAccount2.transfer(bankAccount1, 20));
        Thread t3 = new Thread(() -> bankAccount1.transfer(bankAccount2, 15));
        Thread t4 = new Thread(() -> bankAccount2.transfer(bankAccount1, 25));

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println("BankAccount 1 balance: " + bankAccount1.getBalance());
        System.out.println("BankAccount 2 balance: " + bankAccount2.getBalance());
    }
}
