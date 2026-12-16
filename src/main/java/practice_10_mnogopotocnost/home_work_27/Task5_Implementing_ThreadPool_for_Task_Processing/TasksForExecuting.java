package practice_10_mnogopotocnost.home_work_27.Task5_Implementing_ThreadPool_for_Task_Processing;

public class TasksForExecuting {
    private String taskName;

    public TasksForExecuting(String taskName) {
        this.taskName = taskName;
    }

    public void taskForExecuting() {
        System.out.println("Task: \"" + taskName + "\" is running");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
