package com.study.spring_practice.concurrency;

import java.util.concurrent.atomic.AtomicInteger;

// 並行性：複数の処理が時間上重なり進行する
// 同時性：一つの不可分な単位になるべき演算の集合を構成する
public class Counter {
    private final AtomicInteger count = new AtomicInteger(0);
    // 個々の演算の原子性と、処理全体の原子性は別物である。
    // Check-Then-Act > チェックと実行の間に他の操作が状態を変更できる

    // private int count = 0;

    public void increment() {
        count.incrementAndGet();
        // count++;
        // Read current value > modify value > write new value (Lost Update)
        // Race Condition　> 読み・編集・書きの間に他の操作が状態を変更できる
    }

    public int getCount() {
        // return count;
        return count.get();
    }
}