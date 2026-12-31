package com.study.spring_practice.idempotency;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class EventProcessorTest {

    @Test
    void ignoresDuplicateEvents() {
        List<String> history = new ArrayList<>();

        EventProcessor processor =
                new EventProcessor(history::add);

        assertTrue(processor.process("A"));
        assertFalse(processor.process("A"));
        assertTrue(processor.process("B"));
        assertFalse(processor.process("B"));

        assertEquals(List.of("A", "B"), history);
    }

    @Test
    void allowsRetryAfterFailure() {
        AtomicInteger attempts = new AtomicInteger();

        EventProcessor processor =
                new EventProcessor(id -> {
                    if (attempts.incrementAndGet() == 1) {
                        throw new IllegalStateException();
                    }
                });

        assertThrows(
                IllegalStateException.class,
                () -> processor.process("A")
        );

        assertTrue(processor.process("A"));
        assertFalse(processor.process("A"));

        assertEquals(2, attempts.get());
    }

    @Test
    void preventsConcurrentDuplicateProcessing()
            throws Exception {

        AtomicInteger count = new AtomicInteger();

        EventProcessor processor =
                new EventProcessor(id -> {
                    count.incrementAndGet();

                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException(e);
                    }
                });

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        try {
            Future<Boolean> first =
                    executor.submit(() -> processor.process("A"));

            Future<Boolean> second =
                    executor.submit(() -> processor.process("A"));

            boolean r1 = first.get(3, TimeUnit.SECONDS);
            boolean r2 = second.get(3, TimeUnit.SECONDS);

            assertEquals(1, count.get());
            assertNotEquals(r1, r2);
        } finally {
            executor.shutdownNow();
        }
    }
}
