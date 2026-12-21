# Java Debugging Homework

## Task 1 — Array Index Out of Bounds

**Problem:** The code should print all elements of the array, but instead it throws an exception.

```java
public class DebugTask1 {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        for (int i = 0; i <= numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}
```

## Task 2 — Incorrect Loop Condition

**Problem:** The code should calculate the sum of numbers from 1 to 5, but the result is incorrect.

```java
public class DebugTask2 {
    public static void main(String[] args) {
        int sum = calculateSum(5);
        System.out.println("Sum: " + sum);
    }

    public static int calculateSum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i--) {
            sum += i;
        }
        return sum;
    }
}
```

## Task 3 — Infinite Loop

**Problem:** The code should print numbers from 1 to 5, but the program gets stuck.

```java
public class DebugTask3 {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 5) {
            System.out.println("Number: " + i);
        }
    }
}
```

## Task 4 — NullPointerException

**Problem:** The code should check whether a string is a palindrome, but it throws a NullPointerException.

```java
public class DebugTask4 {
    public static void main(String[] args) {
        System.out.println(isPalindrome(null));
    }

    public static boolean isPalindrome(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }
}
```

## Task 5 — Object Reference

**Problem:** The code should increase a person's age, but the age remains unchanged.

```java
public class DebugTask5 {
    public static void main(String[] args) {
        Person person = new Person("Alice", 25);
        updateAge(person);
        System.out.println("Updated age: " + person.getAge());
    }

    public static void updateAge(Person person) {
        person = new Person(person.getName(), person.getAge() + 1);
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
}
```

## Task 6 — StackOverflowError

**Problem:** The code should print numbers from n down to 1, but the program crashes with a StackOverflowError.

```java
public class DebugTask6 {
    public static void main(String[] args) {
        countdown(5);
    }

    public static void countdown(int n) {
        System.out.println(n);
        countdown(n - 1);
    }
}
```

## Task 7 — Race Condition

**Problem:** Two threads withdraw money from the same account simultaneously, but the balance becomes negative.

```java
public class DebugTask7 {
    private static int balance = 100;

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> withdraw(60));
        Thread t2 = new Thread(() -> withdraw(50));
        t1.start();
        t2.start();
    }

    public static void withdraw(int amount) {
        if (balance >= amount) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) { }
            balance -= amount;
            System.out.println("New balance: " + balance);
        }
    }
}
```

## Task 8 — Comparing Double Values

**Problem:** The code should compare two numbers, but the result does not match expectations.

```java
public class DebugTask8 {
    public static void main(String[] args) {
        double a = 0.1 * 3;
        double b = 0.3;

        if (a == b) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
    }
}
```

## Task 9 — Comparing Strings

**Problem:** The code should check whether two strings are equal, but it does not work as expected.

```java
public class DebugTask9 {
    public static void main(String[] args) {
        String str1 = new String("hello");
        String str2 = new String("hello");

        if (str1 == str2) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
    }
}
```

## Task 10 — ConcurrentModificationException

**Problem:** The code should remove elements from a list, but it throws a ConcurrentModificationException.

```java
import java.util.*;

public class DebugTask10 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(
                Arrays.asList("Alice", "Bob", "Charlie")
        );

        for (String name : names) {
            if (name.startsWith("A")) {
                names.remove(name);
            }
        }
    }
}
```