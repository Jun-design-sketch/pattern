package com.study.spring_practice.async;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class TaskAggregator {
        public int aggregate(
                Supplier<Integer> taskA,
                Supplier<Integer> taskB
        ) {
            CompletableFuture<Integer> future1 =
                    CompletableFuture.supplyAsync(taskA);
            CompletableFuture<Integer> future2 =
                    CompletableFuture.supplyAsync(taskB);

            return future1.join() + future2.join();
        }
}
