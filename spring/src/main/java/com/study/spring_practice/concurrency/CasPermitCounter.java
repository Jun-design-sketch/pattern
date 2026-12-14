package com.study.spring_practice.concurrency;

import java.util.concurrent.atomic.AtomicInteger;

//- 현재 count가 limit 미만이면 1 증가시키고 true를 반환합니다.
//- 이미 한도에 도달했다면 false를 반환합니다.
//- 여러 스레드가 동시에 호출해도 한도를 초과하지 않습니다.
//- synchronized, Lock을 사용하지 않습니다.
//- AtomicInteger의 API를 활용합니다.
public class CasPermitCounter {

    private final int limit;
    private final AtomicInteger count = new AtomicInteger(0);

    public CasPermitCounter(int limit) {
        this.limit = limit;
    }

    // CAS（Compare-And-Swap）
    // 現在値が期待値と一致する場合のみ、値を更新する
    // 比較と更新は不可分な操作として実行される
    // 更新に失敗した場合は、最新の値を取得して再試行する
    public boolean tryAcquire() {
        while (true) {
            int current = count.get();
            if (current >= limit) {
                return false;
            }
            // Optimistic Locking
            // 他処理の介入をブロックせず、読み込んだ情報が有効であるかを確認する
            if (count.compareAndSet(current, current + 1)) {
                return true;
            }
        }
    }

    public int getCount() {
        return count.get();
    }
}