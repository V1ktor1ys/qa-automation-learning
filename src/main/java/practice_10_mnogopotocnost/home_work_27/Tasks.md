# Java Multithreading – Homework

### 1. Creating a Single Thread

**Task:** Write a program that creates a separate thread that prints the message `"Hello from the thread!"` 5 times, with a 1-second delay between messages.

### 2. Creating Two Threads

**Task:** Create two threads. One thread should print `"A"` and the other should print `"B"`. Each thread should print its message 5 times with a short delay between messages.

### 3. Using `volatile`

**Task:** Create a thread that continuously increments a counter. In the main thread, set the `stop` flag to `true` after 2 seconds to stop the thread.

### 4. Using `synchronized`

**Task:** Write a `Counter` class with an `increment()` method that increases the counter value. Create two threads, each of which calls `increment()` 1000 times. Ensure thread safety by using the `synchronized` keyword.

### 5. Implementing a Thread Pool for Task Processing

**Task:** Write a program that uses `ExecutorService` to create a thread pool in which multiple threads process tasks. Each task should simulate a simple test execution with a delay.

The program should:
- Create a thread pool with 4 threads.
- Execute each task with a 2-second delay.
- Print the results in the main thread after all tasks have been completed.

### 6. Parallel Data Processing Using Threads

**Task:** Write a program that creates 3 threads to process elements from a list. Each thread should process 3 elements from the list and print their indices and values.

After all threads have finished, the program should print the overall result:
- The total number of processed elements.
- The sum of the processed elements.

### 7. Implementing Locking with `ReentrantLock`

**Task:** Write a program that simulates a bank account system with multiple threads. Each thread should attempt to transfer money from one account to another.

Use `ReentrantLock` to synchronize access to both accounts and ensure thread safety during money transfers.