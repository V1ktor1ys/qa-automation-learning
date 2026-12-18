package practice_10_mnogopotocnost.home_work_27.Task2_Creating_Two_Threads;

public class TwoTreads implements Runnable {
    private final String message;

    public TwoTreads(String message) {
        this.message = message;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(message);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
