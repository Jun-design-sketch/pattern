package com.study.spring_practice.strategy;
import java.util.function.IntUnaryOperator;

// Strategyパターン：処理方式の分離
// 独自のインターフェースを定義せず、
// Java標準の関数型インターフェースを利用する。
// 計算方式を外部から注入し、具体的な計算処理を委譲する。
public class PriceCalculator {
    private final IntUnaryOperator policy;

    public PriceCalculator(IntUnaryOperator policy) {
        this.policy = policy;
    }

    public int calculate(int price) {
        return policy.applyAsInt(price);
    }
}
