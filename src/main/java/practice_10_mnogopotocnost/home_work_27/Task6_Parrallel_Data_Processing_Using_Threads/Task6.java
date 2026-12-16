package practice_10_mnogopotocnost.home_work_27.Task6_Parrallel_Data_Processing_Using_Threads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task6 {
    static void main(String[] args) throws InterruptedException {
        List<Integer> list = new ArrayList<>(Arrays.asList(5, 10, 5, 20, 25, 30, 35, 40, 45));

        ThreadSum threadSum1 = new ThreadSum("Thread1", list, 0, 3);
        ThreadSum threadSum2 = new ThreadSum("Thread2", list, 3, 6);
        ThreadSum threadSum3 = new ThreadSum("Thread3", list, 6, 9);

        Thread t1 = new Thread(threadSum1);
        Thread t2 = new Thread(threadSum2);
        Thread t3 = new Thread(threadSum3);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("The total number of processed elements: " + (threadSum1.getCount() + threadSum2.getCount()
        + threadSum3.getCount()));
        System.out.println("The sum of the processed elements: " + (threadSum1.getSum() + threadSum2.getSum()
        + threadSum3.getSum()));
    }
}
