package com.study.spring_practice.idempotency;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IdempotentCounterTest {

    @Test
    void ignoresDuplicateRequests() {
        IdempotentCounter counter = new IdempotentCounter();

        assertEquals(0, counter.getCount());

        counter.increment("REQ-001");
        assertEquals(1, counter.getCount());

        counter.increment("REQ-001");
        assertEquals(1, counter.getCount());

        counter.increment("REQ-002");
        assertEquals(2, counter.getCount());

        counter.increment("REQ-001");
        assertEquals(2, counter.getCount());
    }
}