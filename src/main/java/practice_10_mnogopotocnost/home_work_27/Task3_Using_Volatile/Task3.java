package practice_10_mnogopotocnost.home_work_27.Task3_Using_Volatile;

public class Task3 {
    static void main(String[] args) throws InterruptedException {
        UsingVolatile usingVolatile = new UsingVolatile();

        Thread t1 = new Thread(usingVolatile);

        t1.start();

        Thread.sleep(2000);
        usingVolatile.stop();

        t1.join();
    }
}
