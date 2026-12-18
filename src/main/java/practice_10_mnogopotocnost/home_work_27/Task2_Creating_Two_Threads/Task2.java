package practice_10_mnogopotocnost.home_work_27.Task2_Creating_Two_Threads;

public class Task2 {
    static void main(String[] args) throws InterruptedException {

        TwoTreads case1 = new TwoTreads("A");
        TwoTreads case2 = new TwoTreads("B");

        Thread t1 = new Thread(case1);
        Thread t2 = new Thread(case2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}
