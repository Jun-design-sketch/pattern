package com.study.spring_practice.idempotency;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;

// ..= Java DI, React UserFetcher
//- 여러 스레드가 동일한 인스턴스의 process("A")를 동시에 호출해도 handler는 한 번만 실행되어야 합니다.
//- 처리에 성공한 요청 하나만 true를 반환합니다.
//- 나머지 중복 요청은 false를 반환합니다.
//- 기존의 실패 후 재시도 가능 조건도 유지합니다.
//- process()의 시그니처는 변경하지 않습니다.
public class EventProcessor {
    private final Lock lock;
    private final Set<String> processedHistory;
    private final Consumer<String> handler;

    public EventProcessor(Consumer<String> handler) {
        this.handler = handler;
        processedHistory = new HashSet<>();
        lock = new ReentrantLock();
    }

    public boolean process(String eventId) {
        // 排他制御（Mutual Exclusion）
        // 複数のスレッドによる同時実行を制限する
        lock.lock();
        try {
            // 並行性制御（Concurrency Control）
            // 処理済みの確認から処理履歴の登録までをクリティカルセクションとして保護する
            if(processedHistory.contains(eventId)){
                return false;
            } else {
                // 具体的なイベント処理をhandlerに委譲
                handler.accept(eventId);
                // 業務処理と処理履歴の登録の間で障害が発生すると
                // 再実行時に業務処理が重複する可能性がある。
                // これを防ぐには、トランザクション境界を設計し両処理の原子性（Atomicity）を保証する必要がある
                processedHistory.add(eventId);
                return true;
                // どこからどこまでを成功と見なすか
                // == トランザクション境界（Transaction Boundary）
            }
        } finally {
            // finallyによって、処理の成否にかかわらずロックの解放を保証する
            lock.unlock();
        }
    }
}
