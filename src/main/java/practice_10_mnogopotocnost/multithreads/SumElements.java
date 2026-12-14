package practice_10_mnogopotocnost.multithreads;

public class SumElements {
    // посчитать сумму элементов большого массива с помощью разделения на части и использовании нескольких потоков
    // разделим массив на 2 части пополам
    // первый массив: 0 - array.length/2
    // второй массив: array.length/2 + 1 - array.lenght

    private static int[] array = {1, 2, 3, 4, 5};

    static void main(String[] args) throws InterruptedException {
        System.out.println(parallelSum(array));
    }

    public static int parallelSum(int[] array) throws InterruptedException {
        int halfSize = array.length / 2;

        ThreadSum firstHalf = new ThreadSum(array, 0, halfSize);
        ThreadSum secondHalf = new ThreadSum(array, halfSize, array.length);

        Thread t1 = new Thread(firstHalf);
        Thread t2 = new Thread(secondHalf);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        return firstHalf.getSum() + secondHalf.getSum();
    }
}
