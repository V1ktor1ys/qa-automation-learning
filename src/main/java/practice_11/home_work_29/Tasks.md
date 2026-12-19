# Java Unit Testing – Homework

## Part 1: Basic Tasks

### 1. Checking Whether a Number Is Even

**Task:** Write tests for a method that checks whether a number is even:

```java
public boolean isEven(int number) {
    return number % 2 == 0;
}
```

**Tests should cover:**
- Even and odd numbers.
- Zero.
- Negative numbers.

### 2. Counting Vowels in a String

**Task:** Write tests for a method that counts the number of vowels in a string:

```java
public int countVowels(String input) {
    if (input == null) {
        throw new IllegalArgumentException("Input cannot be null");
    }
    return (int) input.toLowerCase().chars()
            .filter(c -> "aeiou".indexOf(c) != -1)
            .count();
}
```

**Tests should cover:**
- Different strings (`"hello"`, `"java"`, `"AEIOU"`, `""`).
- `null` (an exception should be thrown).
- Strings without vowels.

### 3. Reversing a String

**Task:** Write tests for a method that reverses a string:

```java
public String reverse(String input) {
    if (input == null) return null;
    return new StringBuilder(input).reverse().toString();
}
```

**Tests should cover:**
- Regular strings.
- An empty string.
- `null` (should return `null`).

### 4. Finding the Maximum Number in an Array

**Task:** Write tests for a method that finds the maximum number in an array:

```java
public int findMax(int[] numbers) {
    return Arrays.stream(numbers).max().orElseThrow();
}
```

**Tests should cover:**
- A regular array (`[3, 5, 7, 2]`).
- An array with a single element.
- Negative numbers.
- An empty array (an exception should be thrown).

### 5. Checking Whether a Year Is a Leap Year

**Task:** Write tests for a method that checks whether a year is a leap year:

```java
public boolean isLeapYear(int year) {
    return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
}
```

**Tests should cover:**
- Regular years.
- Leap years (`2020`, `2000`, `1600`).
- Years divisible by 100 but not by 400 (`1900`, `2100`).

### 6. Validating an Email Address

**Task:** Write tests for a method that checks whether a string is a valid email address:

```java
public boolean isValidEmail(String email) {
    return email != null && email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$");
}
```

**Tests should cover:**
- Valid and invalid email addresses (`"test@example.com"`, `"bad@.com"`, `"no-at-symbol"`).
- `null`.

### 7. Calculating the Factorial of a Number

**Task:** Write tests for a method that calculates the factorial of a number:

```java
public int factorial(int n) {
    if (n < 0) throw new IllegalArgumentException("Negative numbers not allowed");
    return (n == 0) ? 1 : n * factorial(n - 1);
}
```

**Tests should cover:**
- `0! = 1`.
- Small numbers (`1!`, `5!`, `7!`).
- Negative numbers (an exception should be thrown).

### 8. Finding the Second Largest Number in an Array

**Task:** Write tests for a method that finds the second largest number in an array:

```java
public int findSecondMax(int[] numbers) {
    return Arrays.stream(numbers).distinct().sorted().skip(numbers.length - 2).findFirst().orElseThrow();
}
```

**Tests should cover:**
- Regular arrays.
- An array containing identical numbers.
- An array with a single element (an exception should be thrown).

### 9. Counting Words in a String

**Task:** Write tests for a method that counts the number of words in a string:

```java
public int countWords(String sentence) {
    return sentence.trim().isEmpty() ? 0 : sentence.split("\\s+").length;
}
```

**Tests should cover:**
- An empty string.
- `null`.
- A string containing multiple spaces.

### 10. Validating a Phone Number

**Task:** Write tests for a method that checks whether a phone number is valid:

```java
public boolean isValidPhoneNumber(String phone) {
    return phone.matches("\\+\\d{1,3} \\d{10}");
}
```

**Tests should cover:**
- Valid phone numbers (`"+1 1234567890"`).
- Invalid phone numbers (`"12345"`, `"invalid"`).

---

## Part 2: Additional Tasks (Optional)

### 11. Filtering a List of Numbers (Keep Only Even Numbers)

**Method:**

```java
public List<Integer> filterEvenNumbers(List<Integer> numbers) {
    return numbers.stream()
        .filter(n -> n % 2 == 0)
        .collect(Collectors.toList());
}
```

**Tests should cover:**
- A regular list (`[1, 2, 3, 4, 5, 6]` → `[2, 4, 6]`).
- A list without even numbers.
- An empty list.

### 12. Sorting a List of Strings by Length

**Method:**

```java
public List<String> sortByLength(List<String> words) {
    return words.stream()
        .sorted(Comparator.comparingInt(String::length))
        .collect(Collectors.toList());
}
```

**Tests should cover:**
- `["Java", "C", "Python"]` → `["C", "Java", "Python"]`.
- Strings with the same length (`["aa", "bb", "cc"]`).
- An empty list.

### 13. Checking Whether Two Strings Are Anagrams

**Method:**

```java
public boolean isAnagram(String str1, String str2) {
    if (str1 == null || str2 == null) return false;
    char[] arr1 = str1.toLowerCase().replaceAll("\\s", "").toCharArray();
    char[] arr2 = str2.toLowerCase().replaceAll("\\s", "").toCharArray();
    Arrays.sort(arr1);
    Arrays.sort(arr2);
    return Arrays.equals(arr1, arr2);
}
```

**Tests should cover:**
- `"listen"`, `"silent"` → `true`.
- `"java"`, `"python"` → `false`.
- `null` → `false`.

### 14. Calculating the Average of an Array of Numbers

**Method:**

```java
public double findAverage(int[] numbers) {
    return Arrays.stream(numbers).average().orElseThrow();
}
```

**Tests should cover:**
- `[1, 2, 3, 4, 5]` → `3.0`.
- `[10]` → `10.0`.
- An empty array (an exception should be thrown).

### 15. Converting a List of Strings into a List of Their Lengths

**Method:**

```java
public List<Integer> mapToLengths(List<String> words) {
    return words.stream().map(String::length).collect(Collectors.toList());
}
```

**Tests should cover:**
- `["Java", "C++", "Go"]` → `[4, 3, 2]`.
- An empty list.

### 16. Splitting a String Using a Delimiter

**Method:**

```java
public String[] splitString(String input, String delimiter) {
    return input.split(delimiter);
}
```

**Tests should cover:**
- `"Java,Python,C++"`, `","` → `["Java", "Python", "C++"]`.
- `""`, `","` → `[""]`.
- `"word"`, `","` → `["word"]`.

### 17. Validating a Password (Length, Characters, and Digits)

**Method:**

```java
public boolean isValidPassword(String password) {
    if (password == null || password.length() < 8) return false;
    return password.matches("^(?=.*[A-Z])(?=.*\\d).+$");
}
```

**Tests should cover:**
- `"Password1"` → `true`.
- `"pass"` → `false`.
- `null` → `false`.

### 18. Finding the Greatest Common Divisor (GCD)

**Method:**

```java
public int gcd(int a, int b) {
    return b == 0 ? a : gcd(b, a % b);
}
```

**Tests should cover:**
- `24`, `36` → `12`.
- `101`, `103` → `1`.
- `0`, `10` → `10`.

### 19. Checking Whether a String Is a Valid JSON Object

**Method:**

```java
import com.fasterxml.jackson.databind.ObjectMapper;

public boolean isValidJson(String json) {
    try {
        new ObjectMapper().readTree(json);
        return true;
    } catch (Exception e) {
        return false;
    }
}
```

**Tests should cover:**
- `"{\"key\":\"value\"}"` → `true`.
- `"invalid json"` → `false`.
- `null` → `false`.

### 20. Checking Whether an Array Contains Duplicates

**Method:**

```java
public boolean hasDuplicates(int[] numbers) {
    return Arrays.stream(numbers).distinct().count() != numbers.length;
}
```

**Tests should cover:**
- `[1, 2, 3, 4, 5]` → `false`.
- `[1, 2, 2, 3]` → `true`.
- An empty array → `false`.