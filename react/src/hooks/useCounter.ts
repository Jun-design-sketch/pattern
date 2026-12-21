import { useState } from "react";

// Custom Hook：状態管理と表示処理の分離
// 状態と状態更新ロジックをカプセル化する
// コンポーネントは状態管理の実装詳細を意識せずに利用できる
export function useCounter(initialValue: number) {
    // var count = initialValue;
    const [count, setCount] = useState(initialValue);

    function increment() {
        // closure
        // count++;

        // Functional Updater：
        // 直前の更新結果に基づいて次の状態を計算する
        // AtomicIntegerのようにスレッド安全性保証はしない
        setCount(prev => prev+1);
    }

    function decrement() {
        // count--;
        setCount(prev => prev-1);
    }

    function reset() {
        // count = initialValue;
        setCount(initialValue);
    }

    return {
        count,
        increment,
        decrement,
        reset
    };
}