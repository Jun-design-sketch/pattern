package com.study.spring_practice.concurrency;

public class PermitCounter {
    private final int limit;
    private int count = 0;

    public PermitCounter(int limit) {
        this.limit = limit;
    }

    // 原子性Atomicity、相互排他Mutual Exclusion
    public synchronized boolean tryAcquire() {
        if(count < limit){
            count++;
            return true;
        }
        return false;
    }

    // 可視性Visibility
    // あるスレッドによる変数の変更を、他のスレッドからも観測できること
    // synchronizedは相互排他だけでなく同一のロックを介したメモリの可視性も保証するd
    public synchronized int getCount() {
        return count;
    }
}