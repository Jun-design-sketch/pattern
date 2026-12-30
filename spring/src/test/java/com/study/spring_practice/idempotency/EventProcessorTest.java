package com.study.spring_practice.idempotency;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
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
}
