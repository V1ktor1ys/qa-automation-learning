package practice_12_resenie_problem.home_work_30;

public class Task8_DoubleComparison {
    public static void main(String[] args) {
        double a = 0.1 * 3;
        double b = 0.3;

        if (roundValue(a) == b) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
    }

    public static double roundValue(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
