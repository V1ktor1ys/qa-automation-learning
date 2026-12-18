package practice_10_mnogopotocnost.home_work_27.Task6_Parrallel_Data_Processing_Using_Threads;

import java.util.List;

public class ThreadSum implements Runnable {
    private List<Integer> list;
    private int startIndex;
    private int endIndex;
    private int count = 0;
    private int sum = 0;
    private String threadName;

    public ThreadSum(String threadName, List<Integer> list, int startIndex, int endIndex) {
        this.threadName = threadName;
        this.list = list;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    @Override
    public void run() {
        System.out.println(threadName + " is running...");
        for (int i = startIndex; i < endIndex; i++) {
            sum += list.get(i);
            count++;
            System.out.println("[" + threadName + "] Index: " + i + ", Value: " + list.get(i));
        }
    }

    public int getCount() {
        return this.count;
    }

    public int getSum() {
        return this.sum;
    }
}
