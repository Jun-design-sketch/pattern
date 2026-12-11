package com.study.spring_practice.concurrency;

import org.junit.jupiter.api.Test;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class PermitCounterTest {

    @Test
    void respectsLimit() {
        PermitCounter counter = new PermitCounter(2);

        assertTrue(counter.tryAcquire());
        assertTrue(counter.tryAcquire());
        assertFalse(counter.tryAcquire());

        assertEquals(2, counter.getCount());
    }

    @Test
    void respectsLimitConcurrently()
            throws InterruptedException {

        PermitCounter counter = new PermitCounter(100);
        AtomicInteger success = new AtomicInteger(0);

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                if (counter.tryAcquire()) {
                    success.incrementAndGet();
                }
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        assertEquals(100, counter.getCount());
        assertEquals(100, success.get());
    }
}
