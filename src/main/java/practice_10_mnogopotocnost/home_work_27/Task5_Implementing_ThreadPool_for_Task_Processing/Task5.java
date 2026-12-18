package practice_10_mnogopotocnost.home_work_27.Task5_Implementing_ThreadPool_for_Task_Processing;

import java.util.concurrent.*;

public class Task5 {
    static void main (String[] args) throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(4);

        TasksForExecuting task1 = new TasksForExecuting("T111");
        TasksForExecuting task2 = new TasksForExecuting("T222");
        TasksForExecuting task3 = new TasksForExecuting("T333");
        TasksForExecuting task4 = new TasksForExecuting("T444");
        TasksForExecuting task5 = new TasksForExecuting("T555");
        TasksForExecuting task6 = new TasksForExecuting("T666");
        TasksForExecuting task7 = new TasksForExecuting("T777");
        TasksForExecuting task8 = new TasksForExecuting("T888");

        executorService.execute(task1::taskForExecuting);
        executorService.execute(task2::taskForExecuting);
        executorService.execute(task3::taskForExecuting);
        executorService.execute(task4::taskForExecuting);
        executorService.execute(task5::taskForExecuting);
        executorService.execute(task6::taskForExecuting);
        executorService.execute(task7::taskForExecuting);
        executorService.execute(task8::taskForExecuting);

        executorService.shutdown();

        boolean finished = executorService.awaitTermination(1, TimeUnit.MINUTES);
        if (finished) {
            System.out.println("All Tasks have been processed");
        } else {
            System.out.println("Timeout: Some tasks are still running...");
        }
    }
}
