package com.study.spring_practice.concurrency;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CounterTest {

    @Test
    void incrementSequentially() {
        Counter counter = new Counter();

        for (int i = 0; i < 10000; i++) {
            counter.increment();
        }

        assertEquals(10000, counter.getCount());
    }

    @Test
    void incrementConcurrently()
            throws InterruptedException {

        Counter counter = new Counter();

        // 同じCounterからRunnable生成（Singleton）
        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        assertEquals(200000, counter.getCount());
    }
}
