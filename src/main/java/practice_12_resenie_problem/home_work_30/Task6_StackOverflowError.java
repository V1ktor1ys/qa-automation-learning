package practice_12_resenie_problem.home_work_30;

public class Task6_StackOverflowError {
    public static void main(String[] args) {
        countdown(5);
    }

    public static void countdown(int n) {
        while (n >= 1) {
            System.out.println(n);
            n--;
        }
    }
}
