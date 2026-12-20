package practice_12_resenie_problem.home_work_30;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task10_ConcurrentModificationException {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(
                Arrays.asList("Alice", "Bob", "Charlie")
        );

        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).startsWith("A")) {
                names.remove(i);
                i--;
            }
        }

        System.out.println(names);
    }
}
