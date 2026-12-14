package practice_10_mnogopotocnost.atomic;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounter {
    // считает количество операций по всем потокам

    // Variant-1 without AtomicInteger
//    private int count = 0;
//
//    public void increment() {
//        this.count++;
//    }
//
//    public int getCount() {
//        return this.count;
//    }

    // Variant-2 with AtomicInteger
    public static final AtomicInteger count = new AtomicInteger(0);
}
