package practice_12_resenie_problem.home_work_30;

public class Task4_NullPointerException {
    public static void main(String[] args) {
        System.out.println(isPalindrome("ABCCBA"));
    }

    public static boolean isPalindrome(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }
}
