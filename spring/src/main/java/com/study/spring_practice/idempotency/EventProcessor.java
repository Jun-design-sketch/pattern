package com.study.spring_practice.idempotency;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

// ..= Java DI, React UserFetcher
public class EventProcessor {
    private final Set<String> processedHistory;
    private final Consumer<String> handler;

    public EventProcessor(Consumer<String> handler) {
        this.handler = handler;
        processedHistory = new HashSet<>();
    }

    public boolean process(String eventId) {
        if (processedHistory.contains(eventId)) {
            return false;
        } else {
            handler.accept(eventId);
            // 仮にここでエラーが出る場合、冪等性が保証されない
            // == AllOrNoneなどトランザクションの原子性(Atomicity)が必要
            processedHistory.add(eventId);
            // どこからどこまでを成功と見なすか
            // == トランザクション境界（Transaction Boundary）
            return true;
        }
    }
}
