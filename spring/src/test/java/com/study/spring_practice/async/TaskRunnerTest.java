package com.study.spring_practice.async;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import static org.junit.jupiter.api.Assertions.*;

class TaskRunnerTest {

    @Test
    void runsTask() {
        Executor executor = Runnable::run;
        TaskRunner runner = new TaskRunner(executor);

        List<String> results = new ArrayList<>();

        runner.run(() -> results.add("DONE"));

        assertEquals(List.of("DONE"), results);
    }

    @Test
    void delegatesExecution() {
        List<Runnable> pending = new ArrayList<>();
        Executor executor = pending::add;

        TaskRunner runner = new TaskRunner(executor);
        List<String> results = new ArrayList<>();

        runner.run(() -> results.add("DONE"));

        assertTrue(results.isEmpty());
        assertEquals(1, pending.size());

        pending.get(0).run();

        assertEquals(List.of("DONE"), results);
    }
}