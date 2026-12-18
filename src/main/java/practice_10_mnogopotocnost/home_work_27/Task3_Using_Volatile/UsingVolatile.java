package practice_10_mnogopotocnost.home_work_27.Task3_Using_Volatile;

public class UsingVolatile implements Runnable {
    private int count = 0;
    private volatile boolean stop = false;

    @Override
    public void run() {
        while (!stop) {
            this.count++;
            System.out.println(count);
        }
    }

    public void stop() {
        this.stop = true;
    }
}
