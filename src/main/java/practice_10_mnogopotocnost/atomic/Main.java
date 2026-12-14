package practice_10_mnogopotocnost.atomic;

public class Main {
    static void main(String[] args) throws InterruptedException {
        AtomicCounter atomicCounter = new AtomicCounter();

        // Variant-1
//        Thread t1 = new Thread(() -> {
//            for (int i = 0; i < 1000; i++) {
//                atomicCounter.increment();
//            }
//        });
//        Thread t2 = new Thread(() -> {
//            for (int i = 0; i < 1000; i++) {
//                atomicCounter.increment();
//            }
//        });
//
//        t1.start();
//        t2.start();
//
//        t1.join();
//        t2.join();
//
//        System.out.println(atomicCounter.getCount());

        // Variant-2
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                AtomicCounter.count.incrementAndGet();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                AtomicCounter.count.incrementAndGet();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(AtomicCounter.count);
    }
}
