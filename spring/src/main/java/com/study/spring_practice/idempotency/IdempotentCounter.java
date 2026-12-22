package com.study.spring_practice.idempotency;

import java.util.HashSet;
import java.util.Set;

// 冪等性（Idempotency）
// 同一のリクエストを複数回処理しても、一度処理した場合と同じ結果になる性質
// ここでは処理済みリクエストIDを保持することで、重複実行による状態変更を防ぐ
//
// 注意：
// ・永続性は保証されない。
// ・並行実行時の原子性は保証されない。
public class IdempotentCounter {
    private final Set<String> requested;
    private int count;

    public IdempotentCounter() {
        this.requested = new HashSet<>();
        this.count = 0;
    }

    public void increment(String requestId) {
        if(requested.contains(requestId)) {
            return;
        }
        requested.add(requestId);
        count++;
    }

    public int getCount() {
        return count;
    }
}
