package com.study.spring_practice.async;

import org.junit.jupiter.api.Test;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.*;

class TaskAggregatorTest {

    @Test
    void aggregatesResults() {
        TaskAggregator aggregator = new TaskAggregator();

        int result = aggregator.aggregate(
                () -> 100,
                () -> 200
        );

        assertEquals(300, result);
    }

    @Test
    void tasksCanRunConcurrently() {
        TaskAggregator aggregator = new TaskAggregator();
        CountDownLatch latch = new CountDownLatch(2);

        Supplier<Integer> task = () -> {
            latch.countDown();

            try {
                if (!latch.await(3, TimeUnit.SECONDS)) {
                    throw new IllegalStateException(
                            "Both tasks did not start"
                    );
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }

            return 100;
        };

        assertEquals(200, aggregator.aggregate(task, task));
    }
}