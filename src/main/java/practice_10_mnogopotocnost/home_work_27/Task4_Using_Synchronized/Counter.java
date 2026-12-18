package practice_10_mnogopotocnost.home_work_27.Task4_Using_Synchronized;

public class Counter {
    private int value;

    public synchronized void increment() {
        this.value++;
    }

    public int getValue() {
        return this.value;
    }
}
